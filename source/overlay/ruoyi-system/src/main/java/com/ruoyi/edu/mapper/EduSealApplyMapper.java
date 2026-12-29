package com.ruoyi.edu.mapper;

import java.util.List;
import com.ruoyi.edu.domain.EduSealApply;

/**
 * 教务处用印申请 数据层
 *
 * @author ruoyi
 */
public interface EduSealApplyMapper
{
    public List<EduSealApply> selectEduSealApplyList(EduSealApply eduSealApply);

    public EduSealApply selectEduSealApplyById(Long applyId);

    public int insertEduSealApply(EduSealApply eduSealApply);

    public int updateEduSealApply(EduSealApply eduSealApply);

    public int deleteEduSealApplyByIds(Long[] applyIds);
}
