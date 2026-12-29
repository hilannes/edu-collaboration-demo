package com.ruoyi.edu.mapper;

import java.util.List;
import com.ruoyi.edu.domain.EduOrgContact;

/**
 * 机构联系人及对接账号 数据层
 *
 * @author ruoyi
 */
public interface EduOrgContactMapper
{
    public List<EduOrgContact> selectEduOrgContactList(EduOrgContact eduOrgContact);

    public EduOrgContact selectEduOrgContactById(Long contactId);

    public int countContactByOrgId(Long orgId);

    public int insertEduOrgContact(EduOrgContact eduOrgContact);

    public int updateEduOrgContact(EduOrgContact eduOrgContact);

    public int deleteEduOrgContactByIds(Long[] contactIds);
}
