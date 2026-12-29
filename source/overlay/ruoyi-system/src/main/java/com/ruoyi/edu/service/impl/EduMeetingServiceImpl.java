package com.ruoyi.edu.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.edu.domain.EduMeeting;
import com.ruoyi.edu.mapper.EduMeetingMapper;
import com.ruoyi.edu.service.IEduMeetingService;

/**
 * 教务处会议活动 服务层处理
 *
 * @author ruoyi
 */
@Service
public class EduMeetingServiceImpl implements IEduMeetingService
{
    @Autowired
    private EduMeetingMapper eduMeetingMapper;

    @Override
    public List<EduMeeting> selectEduMeetingList(EduMeeting eduMeeting)
    {
        return eduMeetingMapper.selectEduMeetingList(eduMeeting);
    }

    @Override
    public EduMeeting selectEduMeetingById(Long meetingId)
    {
        return eduMeetingMapper.selectEduMeetingById(meetingId);
    }

    @Override
    public int insertEduMeeting(EduMeeting eduMeeting)
    {
        if (StringUtils.isEmpty(eduMeeting.getStatus()))
        {
            eduMeeting.setStatus("0");
        }
        return eduMeetingMapper.insertEduMeeting(eduMeeting);
    }

    @Override
    public int updateEduMeeting(EduMeeting eduMeeting)
    {
        return eduMeetingMapper.updateEduMeeting(eduMeeting);
    }

    @Override
    public int publishEduMeeting(Long meetingId)
    {
        return updateMeetingStatus(meetingId, "1");
    }

    @Override
    public int finishEduMeeting(Long meetingId)
    {
        return updateMeetingStatus(meetingId, "2");
    }

    @Override
    public int cancelEduMeeting(Long meetingId)
    {
        return updateMeetingStatus(meetingId, "3");
    }

    @Override
    public int deleteEduMeetingByIds(String ids)
    {
        return eduMeetingMapper.deleteEduMeetingByIds(Convert.toLongArray(ids));
    }

    private int updateMeetingStatus(Long meetingId, String status)
    {
        EduMeeting meeting = selectEduMeetingById(meetingId);
        if (meeting == null)
        {
            throw new ServiceException("会议活动不存在");
        }
        meeting.setStatus(status);
        return eduMeetingMapper.updateEduMeeting(meeting);
    }
}
