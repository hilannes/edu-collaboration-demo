package com.ruoyi.edu.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.edu.domain.EduPublicityMaterial;
import com.ruoyi.edu.mapper.EduPublicityMaterialMapper;
import com.ruoyi.edu.service.IEduPublicityMaterialService;

/**
 * 教学宣传素材 服务层处理
 *
 * @author ruoyi
 */
@Service
public class EduPublicityMaterialServiceImpl implements IEduPublicityMaterialService
{
    @Autowired
    private EduPublicityMaterialMapper eduPublicityMaterialMapper;

    @Override
    public List<EduPublicityMaterial> selectEduPublicityMaterialList(EduPublicityMaterial eduPublicityMaterial)
    {
        return eduPublicityMaterialMapper.selectEduPublicityMaterialList(eduPublicityMaterial);
    }

    @Override
    public EduPublicityMaterial selectEduPublicityMaterialById(Long materialId)
    {
        return eduPublicityMaterialMapper.selectEduPublicityMaterialById(materialId);
    }

    @Override
    public int insertEduPublicityMaterial(EduPublicityMaterial eduPublicityMaterial)
    {
        if (StringUtils.isEmpty(eduPublicityMaterial.getStatus()))
        {
            eduPublicityMaterial.setStatus("0");
        }
        return eduPublicityMaterialMapper.insertEduPublicityMaterial(eduPublicityMaterial);
    }

    @Override
    public int updateEduPublicityMaterial(EduPublicityMaterial eduPublicityMaterial)
    {
        return eduPublicityMaterialMapper.updateEduPublicityMaterial(eduPublicityMaterial);
    }

    @Override
    public int changeStatus(Long materialId, String status)
    {
        EduPublicityMaterial material = selectEduPublicityMaterialById(materialId);
        if (material == null)
        {
            throw new ServiceException("宣传素材不存在");
        }
        material.setStatus(status);
        return eduPublicityMaterialMapper.updateEduPublicityMaterial(material);
    }

    @Override
    public int publishMaterial(Long materialId, String publishChannel, String publishUrl)
    {
        EduPublicityMaterial material = selectEduPublicityMaterialById(materialId);
        if (material == null)
        {
            throw new ServiceException("宣传素材不存在");
        }
        material.setStatus("4");
        material.setPublishChannel(publishChannel);
        material.setPublishUrl(publishUrl);
        material.setPublishDate(new Date());
        return eduPublicityMaterialMapper.updateEduPublicityMaterial(material);
    }

    @Override
    public int archiveMaterial(Long materialId, String archiveCode)
    {
        EduPublicityMaterial material = selectEduPublicityMaterialById(materialId);
        if (material == null)
        {
            throw new ServiceException("宣传素材不存在");
        }
        if (StringUtils.isEmpty(archiveCode))
        {
            throw new ServiceException("关联档案编号不能为空");
        }
        material.setStatus("5");
        material.setArchiveCode(archiveCode);
        return eduPublicityMaterialMapper.updateEduPublicityMaterial(material);
    }

    @Override
    public int deleteEduPublicityMaterialByIds(String ids)
    {
        return eduPublicityMaterialMapper.deleteEduPublicityMaterialByIds(Convert.toLongArray(ids));
    }
}
