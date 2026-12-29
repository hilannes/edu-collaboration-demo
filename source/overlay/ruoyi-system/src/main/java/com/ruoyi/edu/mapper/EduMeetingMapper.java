package com.ruoyi.edu.mapper;

import java.util.List;
import com.ruoyi.edu.domain.EduMeeting;

/**
 * 教务处会议活动 数据层
 *
 * @author ruoyi
 */
public interface EduMeetingMapper
{
    public List<EduMeeting> selectEduMeetingList(EduMeeting eduMeeting);

    public EduMeeting selectEduMeetingById(Long meetingId);

    public int insertEduMeeting(EduMeeting eduMeeting);

    public int updateEduMeeting(EduMeeting eduMeeting);

    public int deleteEduMeetingByIds(Long[] meetingIds);
}
