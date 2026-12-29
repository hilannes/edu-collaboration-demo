package com.ruoyi.edu.mapper;

import java.util.List;
import com.ruoyi.edu.domain.EduProject;

/**
 * 教研项目 数据层
 *
 * @author ruoyi
 */
public interface EduProjectMapper
{
    public List<EduProject> selectEduProjectList(EduProject eduProject);

    public EduProject selectEduProjectById(Long projectId);

    public int insertEduProject(EduProject eduProject);

    public int updateEduProject(EduProject eduProject);

    public int deleteEduProjectByIds(Long[] projectIds);
}
