package com.ruoyi.edu.mapper;

import java.util.List;
import com.ruoyi.edu.domain.EduMaterialSubmission;

/**
 * 材料提交记录 数据层
 *
 * @author ruoyi
 */
public interface EduMaterialSubmissionMapper
{
    public List<EduMaterialSubmission> selectEduMaterialSubmissionList(EduMaterialSubmission eduMaterialSubmission);

    public EduMaterialSubmission selectEduMaterialSubmissionById(Long submissionId);

    public int countSubmissionByBatchId(Long batchId);

    public int insertEduMaterialSubmission(EduMaterialSubmission eduMaterialSubmission);

    public int updateEduMaterialSubmission(EduMaterialSubmission eduMaterialSubmission);

    public int deleteEduMaterialSubmissionByIds(Long[] submissionIds);
}
