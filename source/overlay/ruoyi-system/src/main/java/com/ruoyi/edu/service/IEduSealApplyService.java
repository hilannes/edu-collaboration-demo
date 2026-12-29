package com.ruoyi.edu.service;

import java.util.List;
import com.ruoyi.edu.domain.EduSealApply;

/**
 * 教务处用印申请 服务层
 *
 * @author ruoyi
 */
public interface IEduSealApplyService
{
    public List<EduSealApply> selectEduSealApplyList(EduSealApply eduSealApply);

    public EduSealApply selectEduSealApplyById(Long applyId);

    public int insertEduSealApply(EduSealApply eduSealApply);

    public int updateEduSealApply(EduSealApply eduSealApply);

    public int approveEduSealApply(Long applyId, String auditBy);

    public int returnEduSealApply(Long applyId, String auditBy, String returnReason);

    public int sealEduSealApply(Long applyId, String sealManager);

    public int deleteEduSealApplyByIds(String ids);
}
