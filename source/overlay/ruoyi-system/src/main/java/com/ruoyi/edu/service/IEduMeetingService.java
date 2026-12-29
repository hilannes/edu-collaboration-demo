package com.ruoyi.edu.service;

import java.util.List;
import com.ruoyi.edu.domain.EduMeeting;

/**
 * 教务处会议活动 服务层
 *
 * @author ruoyi
 */
public interface IEduMeetingService
{
    public List<EduMeeting> selectEduMeetingList(EduMeeting eduMeeting);

    public EduMeeting selectEduMeetingById(Long meetingId);

    public int insertEduMeeting(EduMeeting eduMeeting);

    public int updateEduMeeting(EduMeeting eduMeeting);

    public int publishEduMeeting(Long meetingId);

    public int finishEduMeeting(Long meetingId);

    public int cancelEduMeeting(Long meetingId);

    public int deleteEduMeetingByIds(String ids);
}
