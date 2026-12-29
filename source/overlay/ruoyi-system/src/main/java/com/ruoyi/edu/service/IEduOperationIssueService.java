package com.ruoyi.edu.service;

import java.util.List;
import com.ruoyi.edu.domain.EduOperationIssue;

/**
 * 教学运行简化工单 服务层
 *
 * @author ruoyi
 */
public interface IEduOperationIssueService
{
    public List<EduOperationIssue> selectEduOperationIssueList(EduOperationIssue eduOperationIssue);

    public EduOperationIssue selectEduOperationIssueById(Long issueId);

    public int insertEduOperationIssue(EduOperationIssue eduOperationIssue);

    public int updateEduOperationIssue(EduOperationIssue eduOperationIssue);

    public int changeStatus(Long issueId, String status);

    public int closeIssue(Long issueId, String handleResult);

    public int deleteEduOperationIssueByIds(String ids);
}
