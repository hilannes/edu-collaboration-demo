package com.ruoyi.edu.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.edu.domain.EduMaterialFile;

/**
 * 材料申报附件 数据层
 *
 * @author ruoyi
 */
public interface EduMaterialFileMapper
{
    public List<EduMaterialFile> selectEduMaterialFileList(EduMaterialFile eduMaterialFile);

    public EduMaterialFile selectEduMaterialFileById(Long fileId);

    public int insertEduMaterialFile(EduMaterialFile eduMaterialFile);

    public int updateEduMaterialFile(EduMaterialFile eduMaterialFile);

    public int deleteEduMaterialFileById(Long fileId);

    public int countBySubmissionId(Long submissionId);

    public String selectAttachmentUrlBySubmissionId(Long submissionId);

    public Long selectOrgIdByLoginName(String loginName);

    public int countAllowedSubmission(@Param("submissionId") Long submissionId, @Param("orgId") Long orgId);
}
