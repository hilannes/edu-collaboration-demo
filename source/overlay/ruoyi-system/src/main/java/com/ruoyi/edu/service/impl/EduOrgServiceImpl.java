package com.ruoyi.edu.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.edu.domain.EduOrg;
import com.ruoyi.edu.mapper.EduOrgContactMapper;
import com.ruoyi.edu.mapper.EduOrgMapper;
import com.ruoyi.edu.service.IEduOrgService;

/**
 * 教学科研机构 服务层处理
 *
 * @author ruoyi
 */
@Service
public class EduOrgServiceImpl implements IEduOrgService
{
    @Autowired
    private EduOrgMapper eduOrgMapper;

    @Autowired
    private EduOrgContactMapper eduOrgContactMapper;

    @Override
    public List<EduOrg> selectEduOrgList(EduOrg eduOrg)
    {
        return eduOrgMapper.selectEduOrgList(eduOrg);
    }

    @Override
    public List<EduOrg> selectEduOrgAll()
    {
        return eduOrgMapper.selectEduOrgAll();
    }

    @Override
    public EduOrg selectEduOrgById(Long orgId)
    {
        return eduOrgMapper.selectEduOrgById(orgId);
    }

    @Override
    public boolean checkOrgNameUnique(EduOrg eduOrg)
    {
        Long orgId = StringUtils.isNull(eduOrg.getOrgId()) ? -1L : eduOrg.getOrgId();
        EduOrg info = eduOrgMapper.checkOrgNameUnique(eduOrg.getOrgName());
        if (StringUtils.isNotNull(info) && info.getOrgId().longValue() != orgId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertEduOrg(EduOrg eduOrg)
    {
        return eduOrgMapper.insertEduOrg(eduOrg);
    }

    @Override
    public int updateEduOrg(EduOrg eduOrg)
    {
        return eduOrgMapper.updateEduOrg(eduOrg);
    }

    @Override
    public int deleteEduOrgByIds(String ids)
    {
        Long[] orgIds = Convert.toLongArray(ids);
        for (Long orgId : orgIds)
        {
            EduOrg eduOrg = selectEduOrgById(orgId);
            if (eduOrgContactMapper.countContactByOrgId(orgId) > 0)
            {
                throw new ServiceException(String.format("%1$s已配置联系人,不能删除", eduOrg.getOrgName()));
            }
        }
        return eduOrgMapper.deleteEduOrgByIds(orgIds);
    }
}
