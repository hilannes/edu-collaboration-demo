package com.ruoyi.edu.service;

import java.util.List;
import com.ruoyi.edu.domain.EduNoticeTask;

/**
 * 教务处通知任务 服务层
 *
 * @author ruoyi
 */
public interface IEduNoticeTaskService
{
    public List<EduNoticeTask> selectEduNoticeTaskList(EduNoticeTask eduNoticeTask);

    public EduNoticeTask selectEduNoticeTaskById(Long noticeId);

    public int insertEduNoticeTask(EduNoticeTask eduNoticeTask);

    public int updateEduNoticeTask(EduNoticeTask eduNoticeTask);

    public int publishEduNoticeTask(Long noticeId, String loginName);

    public int closeEduNoticeTask(Long noticeId);

    public int deleteEduNoticeTaskByIds(String ids);
}
