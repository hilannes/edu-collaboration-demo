package com.ruoyi.edu.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.edu.domain.EduOperationIssue;
import com.ruoyi.edu.mapper.EduOperationIssueMapper;
import com.ruoyi.edu.service.IEduOperationIssueService;

/**
 * 教学运行简化工单 服务层处理
 *
 * @author ruoyi
 */
@Service
public class EduOperationIssueServiceImpl implements IEduOperationIssueService
{
    @Autowired
    private EduOperationIssueMapper eduOperationIssueMapper;

    @Override
    public List<EduOperationIssue> selectEduOperationIssueList(EduOperationIssue eduOperationIssue)
    {
        return eduOperationIssueMapper.selectEduOperationIssueList(eduOperationIssue);
    }

    @Override
    public EduOperationIssue selectEduOperationIssueById(Long issueId)
    {
        return eduOperationIssueMapper.selectEduOperationIssueById(issueId);
    }

    @Override
    public int insertEduOperationIssue(EduOperationIssue eduOperationIssue)
    {
        if (eduOperationIssue.getReportTime() == null)
        {
            eduOperationIssue.setReportTime(new Date());
        }
        if (StringUtils.isEmpty(eduOperationIssue.getStatus()))
        {
            eduOperationIssue.setStatus("0");
        }
        return eduOperationIssueMapper.insertEduOperationIssue(eduOperationIssue);
    }

    @Override
    public int updateEduOperationIssue(EduOperationIssue eduOperationIssue)
    {
        return eduOperationIssueMapper.updateEduOperationIssue(eduOperationIssue);
    }

    @Override
    public int changeStatus(Long issueId, String status)
    {
        EduOperationIssue issue = selectEduOperationIssueById(issueId);
        if (issue == null)
        {
            throw new ServiceException("教学运行工单不存在");
        }
        issue.setStatus(status);
        if ("3".equals(status) && issue.getCloseTime() == null)
        {
            issue.setCloseTime(new Date());
        }
        return eduOperationIssueMapper.updateEduOperationIssue(issue);
    }

    @Override
    public int closeIssue(Long issueId, String handleResult)
    {
        EduOperationIssue issue = selectEduOperationIssueById(issueId);
        if (issue == null)
        {
            throw new ServiceException("教学运行工单不存在");
        }
        if (StringUtils.isEmpty(handleResult))
        {
            throw new ServiceException("处理结果不能为空");
        }
        issue.setHandleResult(handleResult);
        issue.setStatus("3");
        issue.setCloseTime(new Date());
        return eduOperationIssueMapper.updateEduOperationIssue(issue);
    }

    @Override
    public int deleteEduOperationIssueByIds(String ids)
    {
        return eduOperationIssueMapper.deleteEduOperationIssueByIds(Convert.toLongArray(ids));
    }
}
