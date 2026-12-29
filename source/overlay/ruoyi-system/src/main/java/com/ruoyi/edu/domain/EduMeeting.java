package com.ruoyi.edu.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 教务处会议活动 edu_meeting
 *
 * @author ruoyi
 */
public class EduMeeting extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 会议ID */
    @Excel(name = "会议ID", cellType = ColumnType.NUMERIC)
    private Long meetingId;

    /** 会议主题 */
    @Excel(name = "会议主题")
    private String meetingTitle;

    /** 会议类型 */
    @Excel(name = "会议类型", readConverterExp = "1=工作会议,2=评审会议,3=培训活动,4=宣传拍摄,5=其他")
    private String meetingType;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 地点 */
    @Excel(name = "地点")
    private String location;

    /** 主办科室 */
    @Excel(name = "主办科室")
    private String hostDept;

    /** 负责人 */
    @Excel(name = "负责人")
    private String owner;

    /** 参会范围 */
    @Excel(name = "参会范围")
    private String attendeeScope;

    /** 筹备事项 */
    @Excel(name = "筹备事项")
    private String prepareItems;

    /** 会议文件登记 */
    @Excel(name = "会议文件登记")
    private String materialPackUrl;

    /** 签到表地址 */
    @Excel(name = "签到表地址")
    private String signUrl;

    /** 会后任务 */
    @Excel(name = "会后任务")
    private String followTasks;

    /** 状态（0筹备中 1已发布 2已完成 3已取消） */
    @Excel(name = "状态", readConverterExp = "0=筹备中,1=已发布,2=已完成,3=已取消")
    private String status;

    public Long getMeetingId()
    {
        return meetingId;
    }

    public void setMeetingId(Long meetingId)
    {
        this.meetingId = meetingId;
    }

    @NotBlank(message = "会议主题不能为空")
    public String getMeetingTitle()
    {
        return meetingTitle;
    }

    public void setMeetingTitle(String meetingTitle)
    {
        this.meetingTitle = meetingTitle;
    }

    @NotBlank(message = "会议类型不能为空")
    public String getMeetingType()
    {
        return meetingType;
    }

    public void setMeetingType(String meetingType)
    {
        this.meetingType = meetingType;
    }

    @NotNull(message = "开始时间不能为空")
    public Date getStartTime()
    {
        return startTime;
    }

    public void setStartTime(Date startTime)
    {
        this.startTime = startTime;
    }

    public Date getEndTime()
    {
        return endTime;
    }

    public void setEndTime(Date endTime)
    {
        this.endTime = endTime;
    }

    public String getLocation()
    {
        return location;
    }

    public void setLocation(String location)
    {
        this.location = location;
    }

    public String getHostDept()
    {
        return hostDept;
    }

    public void setHostDept(String hostDept)
    {
        this.hostDept = hostDept;
    }

    public String getOwner()
    {
        return owner;
    }

    public void setOwner(String owner)
    {
        this.owner = owner;
    }

    public String getAttendeeScope()
    {
        return attendeeScope;
    }

    public void setAttendeeScope(String attendeeScope)
    {
        this.attendeeScope = attendeeScope;
    }

    public String getPrepareItems()
    {
        return prepareItems;
    }

    public void setPrepareItems(String prepareItems)
    {
        this.prepareItems = prepareItems;
    }

    public String getMaterialPackUrl()
    {
        return materialPackUrl;
    }

    public void setMaterialPackUrl(String materialPackUrl)
    {
        this.materialPackUrl = materialPackUrl;
    }

    public String getSignUrl()
    {
        return signUrl;
    }

    public void setSignUrl(String signUrl)
    {
        this.signUrl = signUrl;
    }

    public String getFollowTasks()
    {
        return followTasks;
    }

    public void setFollowTasks(String followTasks)
    {
        this.followTasks = followTasks;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("meetingId", getMeetingId())
                .append("meetingTitle", getMeetingTitle())
                .append("meetingType", getMeetingType())
                .append("startTime", getStartTime())
                .append("endTime", getEndTime())
                .append("location", getLocation())
                .append("hostDept", getHostDept())
                .append("owner", getOwner())
                .append("attendeeScope", getAttendeeScope())
                .append("prepareItems", getPrepareItems())
                .append("materialPackUrl", getMaterialPackUrl())
                .append("signUrl", getSignUrl())
                .append("followTasks", getFollowTasks())
                .append("status", getStatus())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}
