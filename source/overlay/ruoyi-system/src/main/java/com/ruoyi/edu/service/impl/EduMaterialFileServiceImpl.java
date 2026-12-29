package com.ruoyi.edu.service.impl;

import java.io.IOException;
import java.util.Date;
import java.util.List;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.edu.domain.EduMaterialFile;
import com.ruoyi.edu.domain.EduMaterialSubmission;
import com.ruoyi.edu.mapper.EduMaterialFileMapper;
import com.ruoyi.edu.mapper.EduMaterialSubmissionMapper;
import com.ruoyi.edu.service.IEduMaterialFileService;

/**
 * 材料申报附件 服务层处理
 *
 * @author ruoyi
 */
@Service
public class EduMaterialFileServiceImpl implements IEduMaterialFileService
{
    @Autowired
    private EduMaterialFileMapper eduMaterialFileMapper;

    @Autowired
    private EduMaterialSubmissionMapper eduMaterialSubmissionMapper;

    @Override
    public List<EduMaterialFile> selectEduMaterialFileList(EduMaterialFile eduMaterialFile)
    {
        return eduMaterialFileMapper.selectEduMaterialFileList(eduMaterialFile);
    }

    @Override
    public EduMaterialFile selectEduMaterialFileById(Long fileId)
    {
        return eduMaterialFileMapper.selectEduMaterialFileById(fileId);
    }

    @Override
    public int uploadMaterialFiles(Long submissionId, MultipartFile[] files, String loginName) throws IOException
    {
        EduMaterialSubmission submission = requireEditableSubmission(submissionId);
        if (files == null || files.length == 0)
        {
            throw new ServiceException("请先选择需要上传的材料文件。");
        }
        int rows = 0;
        for (MultipartFile file : files)
        {
            if (file == null || file.isEmpty())
            {
                continue;
            }
            rows += insertUploadedFile(submission, file, loginName);
        }
        syncSubmissionFileSummary(submissionId);
        return rows;
    }

    @Override
    public int replaceMaterialFile(Long fileId, MultipartFile file, String loginName) throws IOException
    {
        if (file == null || file.isEmpty())
        {
            throw new ServiceException("请先选择替换文件。");
        }
        EduMaterialFile materialFile = eduMaterialFileMapper.selectEduMaterialFileById(fileId);
        if (materialFile == null)
        {
            throw new ServiceException("材料文件不存在。");
        }
        EduMaterialSubmission submission = requireEditableSubmission(materialFile.getSubmissionId());
        String uploadPath = FileUploadUtils.upload(RuoYiConfig.getUploadPath() + "/edu/material", file);
        materialFile.setBatchId(submission.getBatchId());
        materialFile.setOriginalName(file.getOriginalFilename());
        materialFile.setStoredName(FilenameUtils.getName(uploadPath));
        materialFile.setFilePath(uploadPath);
        materialFile.setFileSize(file.getSize());
        materialFile.setFileType(FilenameUtils.getExtension(file.getOriginalFilename()));
        materialFile.setUploadBy(loginName);
        materialFile.setUploadTime(new Date());
        materialFile.setStatus("0");
        int rows = eduMaterialFileMapper.updateEduMaterialFile(materialFile);
        syncSubmissionFileSummary(materialFile.getSubmissionId());
        return rows;
    }

    @Override
    public int deleteEduMaterialFileById(Long fileId, String loginName)
    {
        EduMaterialFile materialFile = eduMaterialFileMapper.selectEduMaterialFileById(fileId);
        if (materialFile == null)
        {
            throw new ServiceException("材料文件不存在。");
        }
        requireEditableSubmission(materialFile.getSubmissionId());
        int rows = eduMaterialFileMapper.deleteEduMaterialFileById(fileId);
        syncSubmissionFileSummary(materialFile.getSubmissionId());
        return rows;
    }

    @Override
    public boolean canManageSubmission(Long submissionId, String loginName, boolean staff)
    {
        if (staff)
        {
            return true;
        }
        Long orgId = eduMaterialFileMapper.selectOrgIdByLoginName(loginName);
        return orgId != null && eduMaterialFileMapper.countAllowedSubmission(submissionId, orgId) > 0;
    }

    @Override
    public boolean canManageFile(Long fileId, String loginName, boolean staff)
    {
        EduMaterialFile materialFile = eduMaterialFileMapper.selectEduMaterialFileById(fileId);
        return materialFile != null && canManageSubmission(materialFile.getSubmissionId(), loginName, staff);
    }

    @Override
    public Long selectOrgIdByLoginName(String loginName)
    {
        return eduMaterialFileMapper.selectOrgIdByLoginName(loginName);
    }

    private int insertUploadedFile(EduMaterialSubmission submission, MultipartFile file, String loginName) throws IOException
    {
        String uploadPath = FileUploadUtils.upload(RuoYiConfig.getUploadPath() + "/edu/material", file);
        EduMaterialFile materialFile = new EduMaterialFile();
        materialFile.setBatchId(submission.getBatchId());
        materialFile.setSubmissionId(submission.getSubmissionId());
        materialFile.setOriginalName(file.getOriginalFilename());
        materialFile.setStoredName(FilenameUtils.getName(uploadPath));
        materialFile.setFilePath(uploadPath);
        materialFile.setFileSize(file.getSize());
        materialFile.setFileType(FilenameUtils.getExtension(file.getOriginalFilename()));
        materialFile.setUploadBy(loginName);
        materialFile.setUploadTime(new Date());
        materialFile.setStatus("0");
        materialFile.setSourceModule("材料申报");
        materialFile.setCreateBy(loginName);
        return eduMaterialFileMapper.insertEduMaterialFile(materialFile);
    }

    private EduMaterialSubmission requireEditableSubmission(Long submissionId)
    {
        EduMaterialSubmission submission = eduMaterialSubmissionMapper.selectEduMaterialSubmissionById(submissionId);
        if (submission == null)
        {
            throw new ServiceException("提交记录不存在。");
        }
        if ("3".equals(submission.getAuditStatus()) || "4".equals(submission.getAuditStatus()))
        {
            throw new ServiceException("材料已审核通过或归档，不能替换或删除文件。");
        }
        return submission;
    }

    private void syncSubmissionFileSummary(Long submissionId)
    {
        EduMaterialSubmission submission = eduMaterialSubmissionMapper.selectEduMaterialSubmissionById(submissionId);
        EduMaterialSubmission update = new EduMaterialSubmission();
        update.setSubmissionId(submissionId);
        update.setFileCount(eduMaterialFileMapper.countBySubmissionId(submissionId));
        String attachmentUrl = eduMaterialFileMapper.selectAttachmentUrlBySubmissionId(submissionId);
        update.setAttachmentUrl(attachmentUrl == null ? "" : attachmentUrl);
        if (submission != null && ("0".equals(submission.getAuditStatus()) || "2".equals(submission.getAuditStatus())))
        {
            update.setAuditStatus("1");
            update.setPrecheckStatus("0");
            update.setPrecheckResult("材料已补充或更新，等待教务处重新预审。");
            update.setReturnReason("");
        }
        eduMaterialSubmissionMapper.updateEduMaterialSubmission(update);
    }
}
