package com.ruoyi.edu.service;

import java.util.List;
import com.ruoyi.edu.domain.EduOrg;

/**
 * 教学科研机构 服务层
 *
 * @author ruoyi
 */
public interface IEduOrgService
{
    public List<EduOrg> selectEduOrgList(EduOrg eduOrg);

    public List<EduOrg> selectEduOrgAll();

    public EduOrg selectEduOrgById(Long orgId);

    public boolean checkOrgNameUnique(EduOrg eduOrg);

    public int insertEduOrg(EduOrg eduOrg);

    public int updateEduOrg(EduOrg eduOrg);

    public int deleteEduOrgByIds(String ids);
}
