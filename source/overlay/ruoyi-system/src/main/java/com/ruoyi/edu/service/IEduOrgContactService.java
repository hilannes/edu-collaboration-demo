package com.ruoyi.edu.service;

import java.util.List;
import com.ruoyi.edu.domain.EduOrgContact;

/**
 * 机构联系人及对接账号 服务层
 *
 * @author ruoyi
 */
public interface IEduOrgContactService
{
    public List<EduOrgContact> selectEduOrgContactList(EduOrgContact eduOrgContact);

    public EduOrgContact selectEduOrgContactById(Long contactId);

    public int insertEduOrgContact(EduOrgContact eduOrgContact);

    public int updateEduOrgContact(EduOrgContact eduOrgContact);

    public int deleteEduOrgContactByIds(String ids);
}
