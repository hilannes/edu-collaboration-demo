package com.ruoyi.edu.mapper;

import java.util.List;
import com.ruoyi.edu.domain.EduOrg;

/**
 * 教学科研机构 数据层
 *
 * @author ruoyi
 */
public interface EduOrgMapper
{
    public List<EduOrg> selectEduOrgList(EduOrg eduOrg);

    public List<EduOrg> selectEduOrgAll();

    public EduOrg selectEduOrgById(Long orgId);

    public EduOrg checkOrgNameUnique(String orgName);

    public int insertEduOrg(EduOrg eduOrg);

    public int updateEduOrg(EduOrg eduOrg);

    public int deleteEduOrgByIds(Long[] orgIds);
}
