package com.ruoyi.edu.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.edu.domain.EduMaterialSubmission;
import com.ruoyi.edu.mapper.EduMaterialSubmissionMapper;
import com.ruoyi.edu.service.IEduMaterialSubmissionService;

/**
 * 材料提交记录 服务层处理
 *
 * @author ruoyi
 */
@Service
public class EduMaterialSubmissionServiceImpl implements IEduMaterialSubmissionService
{
    @Autowired
    private EduMaterialSubmissionMapper eduMaterialSubmissionMapper;

    @Override
    public List<EduMaterialSubmission> selectEduMaterialSubmissionList(EduMaterialSubmission eduMaterialSubmission)
    {
        return eduMaterialSubmissionMapper.selectEduMaterialSubmissionList(eduMaterialSubmission);
    }

    @Override
    public EduMaterialSubmission selectEduMaterialSubmissionById(Long submissionId)
    {
        return eduMaterialSubmissionMapper.selectEduMaterialSubmissionById(submissionId);
    }

    @Override
    public int insertEduMaterialSubmission(EduMaterialSubmission eduMaterialSubmission)
    {
        if (eduMaterialSubmission.getSubmitTime() == null)
        {
            eduMaterialSubmission.setSubmitTime(new Date());
        }
        if (StringUtils.isEmpty(eduMaterialSubmission.getPrecheckStatus()))
        {
            eduMaterialSubmission.setPrecheckStatus("0");
        }
        if (StringUtils.isEmpty(eduMaterialSubmission.getAuditStatus()))
        {
            eduMaterialSubmission.setAuditStatus("1");
        }
        if (eduMaterialSubmission.getFileCount() == null)
        {
            eduMaterialSubmission.setFileCount(0);
        }
        if (eduMaterialSubmission.getAttachmentUrl() == null)
        {
            eduMaterialSubmission.setAttachmentUrl("");
        }
        return eduMaterialSubmissionMapper.insertEduMaterialSubmission(eduMaterialSubmission);
    }

    @Override
    public int updateEduMaterialSubmission(EduMaterialSubmission eduMaterialSubmission)
    {
        return eduMaterialSubmissionMapper.updateEduMaterialSubmission(eduMaterialSubmission);
    }

    @Override
    public int precheckEduMaterialSubmission(Long submissionId)
    {
        EduMaterialSubmission submission = selectEduMaterialSubmissionById(submissionId);
        if (submission == null)
        {
            throw new ServiceException("提交记录不存在");
        }
        if (submission.getFileCount() == null || submission.getFileCount() <= 0)
        {
            throw new ServiceException("该提交记录尚未上传材料文件，不能通过预审");
        }
        submission.setPrecheckStatus("1");
        submission.setPrecheckResult("预审通过：已登记材料文件，提交机构、申报入口和文件数量等基础信息完整。");
        return eduMaterialSubmissionMapper.updateEduMaterialSubmission(submission);
    }

    @Override
    public int approveEduMaterialSubmission(Long submissionId)
    {
        EduMaterialSubmission submission = selectEduMaterialSubmissionById(submissionId);
        if (submission == null)
        {
            throw new ServiceException("提交记录不存在");
        }
        submission.setAuditStatus("3");
        submission.setReturnReason("");
        if (StringUtils.isEmpty(submission.getPrecheckStatus()) || "0".equals(submission.getPrecheckStatus()))
        {
            submission.setPrecheckStatus("1");
            submission.setPrecheckResult("预审通过：人工审核通过时同步确认基础信息。");
        }
        return eduMaterialSubmissionMapper.updateEduMaterialSubmission(submission);
    }

    @Override
    public int returnEduMaterialSubmission(Long submissionId, String returnReason)
    {
        if (StringUtils.isEmpty(returnReason))
        {
            throw new ServiceException("退回原因不能为空");
        }
        EduMaterialSubmission submission = selectEduMaterialSubmissionById(submissionId);
        if (submission == null)
        {
            throw new ServiceException("提交记录不存在");
        }
        submission.setPrecheckStatus("2");
        submission.setPrecheckResult("预审异常：需按退回原因补正后重新提交。");
        submission.setAuditStatus("2");
        submission.setReturnReason(returnReason);
        return eduMaterialSubmissionMapper.updateEduMaterialSubmission(submission);
    }

    @Override
    public int archiveEduMaterialSubmission(Long submissionId, String archiveCode)
    {
        if (StringUtils.isEmpty(archiveCode))
        {
            throw new ServiceException("归档编号不能为空");
        }
        EduMaterialSubmission submission = selectEduMaterialSubmissionById(submissionId);
        if (submission == null)
        {
            throw new ServiceException("提交记录不存在");
        }
        if (!"3".equals(submission.getAuditStatus()) && !"4".equals(submission.getAuditStatus()))
        {
            throw new ServiceException("材料审核通过后才能归档");
        }
        submission.setAuditStatus("4");
        submission.setArchiveCode(archiveCode);
        return eduMaterialSubmissionMapper.updateEduMaterialSubmission(submission);
    }

    @Override
    public int deleteEduMaterialSubmissionByIds(String ids)
    {
        return eduMaterialSubmissionMapper.deleteEduMaterialSubmissionByIds(Convert.toLongArray(ids));
    }
}
