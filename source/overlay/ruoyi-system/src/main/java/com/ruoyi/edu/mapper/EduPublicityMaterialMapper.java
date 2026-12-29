package com.ruoyi.edu.mapper;

import java.util.List;
import com.ruoyi.edu.domain.EduPublicityMaterial;

/**
 * 教学宣传素材 数据层
 *
 * @author ruoyi
 */
public interface EduPublicityMaterialMapper
{
    public List<EduPublicityMaterial> selectEduPublicityMaterialList(EduPublicityMaterial eduPublicityMaterial);

    public EduPublicityMaterial selectEduPublicityMaterialById(Long materialId);

    public int insertEduPublicityMaterial(EduPublicityMaterial eduPublicityMaterial);

    public int updateEduPublicityMaterial(EduPublicityMaterial eduPublicityMaterial);

    public int deleteEduPublicityMaterialByIds(Long[] materialIds);
}
