package com.ruoyi.edu.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 教学运行简化工单 edu_operation_issue
 *
 * @author ruoyi
 */
public class EduOperationIssue extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 工单ID */
    @Excel(name = "工单ID", cellType = ColumnType.NUMERIC)
    private Long issueId;

    /** 问题标题 */
    @Excel(name = "问题标题")
    private String issueTitle;

    /** 问题分类 */
    @Excel(name = "问题分类", readConverterExp = "1=教学安排,2=材料报送,3=系统使用,4=会议活动,5=用印咨询,6=其他")
    private String issueType;

    /** 来源机构ID */
    private Long orgId;

    /** 来源机构 */
    @Excel(name = "来源机构")
    private String orgName;

    /** 反馈人 */
    @Excel(name = "反馈人")
    private String reporter;

    /** 联系方式 */
    @Excel(name = "联系方式")
    private String contactPhone;

    /** 责任人 */
    @Excel(name = "责任人")
    private String owner;

    /** 反馈时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "反馈时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date reportTime;

    /** 截止时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "截止时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date dueDate;

    /** 问题描述 */
    @Excel(name = "问题描述")
    private String issueDesc;

    /** 处理结果 */
    @Excel(name = "处理结果")
    private String handleResult;

    /** 关闭时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "关闭时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date closeTime;

    /** 状态（0待处理 1处理中 2待确认 3已关闭） */
    @Excel(name = "状态", readConverterExp = "0=待处理,1=处理中,2=待确认,3=已关闭")
    private String status;

    public Long getIssueId()
    {
        return issueId;
    }

    public void setIssueId(Long issueId)
    {
        this.issueId = issueId;
    }

    @NotBlank(message = "问题标题不能为空")
    public String getIssueTitle()
    {
        return issueTitle;
    }

    public void setIssueTitle(String issueTitle)
    {
        this.issueTitle = issueTitle;
    }

    @NotBlank(message = "问题分类不能为空")
    public String getIssueType()
    {
        return issueType;
    }

    public void setIssueType(String issueType)
    {
        this.issueType = issueType;
    }

    public Long getOrgId()
    {
        return orgId;
    }

    public void setOrgId(Long orgId)
    {
        this.orgId = orgId;
    }

    public String getOrgName()
    {
        return orgName;
    }

    public void setOrgName(String orgName)
    {
        this.orgName = orgName;
    }

    public String getReporter()
    {
        return reporter;
    }

    public void setReporter(String reporter)
    {
        this.reporter = reporter;
    }

    public String getContactPhone()
    {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone)
    {
        this.contactPhone = contactPhone;
    }

    public String getOwner()
    {
        return owner;
    }

    public void setOwner(String owner)
    {
        this.owner = owner;
    }

    public Date getReportTime()
    {
        return reportTime;
    }

    public void setReportTime(Date reportTime)
    {
        this.reportTime = reportTime;
    }

    public Date getDueDate()
    {
        return dueDate;
    }

    public void setDueDate(Date dueDate)
    {
        this.dueDate = dueDate;
    }

    public String getIssueDesc()
    {
        return issueDesc;
    }

    public void setIssueDesc(String issueDesc)
    {
        this.issueDesc = issueDesc;
    }

    public String getHandleResult()
    {
        return handleResult;
    }

    public void setHandleResult(String handleResult)
    {
        this.handleResult = handleResult;
    }

    public Date getCloseTime()
    {
        return closeTime;
    }

    public void setCloseTime(Date closeTime)
    {
        this.closeTime = closeTime;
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
                .append("issueId", getIssueId())
                .append("issueTitle", getIssueTitle())
                .append("issueType", getIssueType())
                .append("orgId", getOrgId())
                .append("orgName", getOrgName())
                .append("reporter", getReporter())
                .append("contactPhone", getContactPhone())
                .append("owner", getOwner())
                .append("reportTime", getReportTime())
                .append("dueDate", getDueDate())
                .append("issueDesc", getIssueDesc())
                .append("handleResult", getHandleResult())
                .append("closeTime", getCloseTime())
                .append("status", getStatus())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}
