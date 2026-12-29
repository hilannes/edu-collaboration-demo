package com.ruoyi.edu.service;

import java.io.IOException;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.edu.domain.EduMaterialFile;

/**
 * 材料申报附件 服务层
 *
 * @author ruoyi
 */
public interface IEduMaterialFileService
{
    public List<EduMaterialFile> selectEduMaterialFileList(EduMaterialFile eduMaterialFile);

    public EduMaterialFile selectEduMaterialFileById(Long fileId);

    public int uploadMaterialFiles(Long submissionId, MultipartFile[] files, String loginName) throws IOException;

    public int replaceMaterialFile(Long fileId, MultipartFile file, String loginName) throws IOException;

    public int deleteEduMaterialFileById(Long fileId, String loginName);

    public boolean canManageSubmission(Long submissionId, String loginName, boolean staff);

    public boolean canManageFile(Long fileId, String loginName, boolean staff);

    public Long selectOrgIdByLoginName(String loginName);
}
