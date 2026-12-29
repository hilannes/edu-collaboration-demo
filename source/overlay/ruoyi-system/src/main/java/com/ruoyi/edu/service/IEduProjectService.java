package com.ruoyi.edu.service;

import java.util.List;
import com.ruoyi.edu.domain.EduProject;

/**
 * 教研项目 服务层
 *
 * @author ruoyi
 */
public interface IEduProjectService
{
    public List<EduProject> selectEduProjectList(EduProject eduProject);

    public EduProject selectEduProjectById(Long projectId);

    public int insertEduProject(EduProject eduProject);

    public int updateEduProject(EduProject eduProject);

    public int changeEduProjectStatus(Long projectId, String status);

    public int archiveEduProject(Long projectId, String archiveCode);

    public int deleteEduProjectByIds(String ids);
}
