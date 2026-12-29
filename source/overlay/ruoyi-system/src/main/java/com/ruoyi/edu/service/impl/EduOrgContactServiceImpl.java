package com.ruoyi.edu.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.edu.domain.EduOrgContact;
import com.ruoyi.edu.mapper.EduOrgContactMapper;
import com.ruoyi.edu.service.IEduOrgContactService;

/**
 * 机构联系人及对接账号 服务层处理
 *
 * @author ruoyi
 */
@Service
public class EduOrgContactServiceImpl implements IEduOrgContactService
{
    @Autowired
    private EduOrgContactMapper eduOrgContactMapper;

    @Override
    public List<EduOrgContact> selectEduOrgContactList(EduOrgContact eduOrgContact)
    {
        return eduOrgContactMapper.selectEduOrgContactList(eduOrgContact);
    }

    @Override
    public EduOrgContact selectEduOrgContactById(Long contactId)
    {
        return eduOrgContactMapper.selectEduOrgContactById(contactId);
    }

    @Override
    public int insertEduOrgContact(EduOrgContact eduOrgContact)
    {
        return eduOrgContactMapper.insertEduOrgContact(eduOrgContact);
    }

    @Override
    public int updateEduOrgContact(EduOrgContact eduOrgContact)
    {
        return eduOrgContactMapper.updateEduOrgContact(eduOrgContact);
    }

    @Override
    public int deleteEduOrgContactByIds(String ids)
    {
        return eduOrgContactMapper.deleteEduOrgContactByIds(Convert.toLongArray(ids));
    }
}
