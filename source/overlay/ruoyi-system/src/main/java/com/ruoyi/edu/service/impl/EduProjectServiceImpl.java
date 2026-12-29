package com.ruoyi.edu.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.edu.domain.EduProject;
import com.ruoyi.edu.mapper.EduProjectMapper;
import com.ruoyi.edu.service.IEduProjectService;

/**
 * 教研项目 服务层处理
 *
 * @author ruoyi
 */
@Service
public class EduProjectServiceImpl implements IEduProjectService
{
    @Autowired
    private EduProjectMapper eduProjectMapper;

    @Override
    public List<EduProject> selectEduProjectList(EduProject eduProject)
    {
        return eduProjectMapper.selectEduProjectList(eduProject);
    }

    @Override
    public EduProject selectEduProjectById(Long projectId)
    {
        return eduProjectMapper.selectEduProjectById(projectId);
    }

    @Override
    public int insertEduProject(EduProject eduProject)
    {
        if (StringUtils.isEmpty(eduProject.getStatus()))
        {
            eduProject.setStatus("0");
        }
        return eduProjectMapper.insertEduProject(eduProject);
    }

    @Override
    public int updateEduProject(EduProject eduProject)
    {
        return eduProjectMapper.updateEduProject(eduProject);
    }

    @Override
    public int changeEduProjectStatus(Long projectId, String status)
    {
        EduProject project = selectEduProjectById(projectId);
        if (project == null)
        {
            throw new ServiceException("教研项目不存在");
        }
        project.setStatus(status);
        return eduProjectMapper.updateEduProject(project);
    }

    @Override
    public int archiveEduProject(Long projectId, String archiveCode)
    {
        if (StringUtils.isEmpty(archiveCode))
        {
            throw new ServiceException("档案编号不能为空");
        }
        EduProject project = selectEduProjectById(projectId);
        if (project == null)
        {
            throw new ServiceException("教研项目不存在");
        }
        project.setStatus("4");
        project.setArchiveCode(archiveCode);
        return eduProjectMapper.updateEduProject(project);
    }

    @Override
    public int deleteEduProjectByIds(String ids)
    {
        return eduProjectMapper.deleteEduProjectByIds(Convert.toLongArray(ids));
    }
}
