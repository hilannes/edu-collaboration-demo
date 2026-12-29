package com.ruoyi.edu.mapper;

import java.util.List;
import com.ruoyi.edu.domain.EduOperationIssue;

/**
 * 教学运行简化工单 数据层
 *
 * @author ruoyi
 */
public interface EduOperationIssueMapper
{
    public List<EduOperationIssue> selectEduOperationIssueList(EduOperationIssue eduOperationIssue);

    public EduOperationIssue selectEduOperationIssueById(Long issueId);

    public int insertEduOperationIssue(EduOperationIssue eduOperationIssue);

    public int updateEduOperationIssue(EduOperationIssue eduOperationIssue);

    public int deleteEduOperationIssueByIds(Long[] issueIds);
}
