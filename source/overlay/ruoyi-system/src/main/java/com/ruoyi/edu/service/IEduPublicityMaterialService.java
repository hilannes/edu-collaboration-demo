package com.ruoyi.edu.service;

import java.util.List;
import com.ruoyi.edu.domain.EduPublicityMaterial;

/**
 * 教学宣传素材 服务层
 *
 * @author ruoyi
 */
public interface IEduPublicityMaterialService
{
    public List<EduPublicityMaterial> selectEduPublicityMaterialList(EduPublicityMaterial eduPublicityMaterial);

    public EduPublicityMaterial selectEduPublicityMaterialById(Long materialId);

    public int insertEduPublicityMaterial(EduPublicityMaterial eduPublicityMaterial);

    public int updateEduPublicityMaterial(EduPublicityMaterial eduPublicityMaterial);

    public int changeStatus(Long materialId, String status);

    public int publishMaterial(Long materialId, String publishChannel, String publishUrl);

    public int archiveMaterial(Long materialId, String archiveCode);

    public int deleteEduPublicityMaterialByIds(String ids);
}
