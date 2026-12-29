package com.ruoyi.edu.service;

import java.util.List;
import com.ruoyi.edu.domain.EduMaterialSubmission;

/**
 * 材料提交记录 服务层
 *
 * @author ruoyi
 */
public interface IEduMaterialSubmissionService
{
    public List<EduMaterialSubmission> selectEduMaterialSubmissionList(EduMaterialSubmission eduMaterialSubmission);

    public EduMaterialSubmission selectEduMaterialSubmissionById(Long submissionId);

    public int insertEduMaterialSubmission(EduMaterialSubmission eduMaterialSubmission);

    public int updateEduMaterialSubmission(EduMaterialSubmission eduMaterialSubmission);

    public int precheckEduMaterialSubmission(Long submissionId);

    public int approveEduMaterialSubmission(Long submissionId);

    public int returnEduMaterialSubmission(Long submissionId, String returnReason);

    public int archiveEduMaterialSubmission(Long submissionId, String archiveCode);

    public int deleteEduMaterialSubmissionByIds(String ids);
}
