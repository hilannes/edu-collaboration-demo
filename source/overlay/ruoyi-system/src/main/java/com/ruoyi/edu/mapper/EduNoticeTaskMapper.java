package com.ruoyi.edu.mapper;

import java.util.List;
import com.ruoyi.edu.domain.EduNoticeTask;

/**
 * 教务处通知任务 数据层
 *
 * @author ruoyi
 */
public interface EduNoticeTaskMapper
{
    public List<EduNoticeTask> selectEduNoticeTaskList(EduNoticeTask eduNoticeTask);

    public EduNoticeTask selectEduNoticeTaskById(Long noticeId);

    public int insertEduNoticeTask(EduNoticeTask eduNoticeTask);

    public int updateEduNoticeTask(EduNoticeTask eduNoticeTask);

    public int deleteEduNoticeTaskByIds(Long[] noticeIds);
}
