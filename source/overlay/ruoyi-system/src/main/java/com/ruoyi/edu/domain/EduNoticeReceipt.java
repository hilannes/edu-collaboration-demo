package com.ruoyi.edu.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 教务处通知回执 edu_notice_receipt
 *
 * @author ruoyi
 */
public class EduNoticeReceipt extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 回执ID */
    @Excel(name = "回执ID", cellType = ColumnType.NUMERIC)
    private Long receiptId;

    /** 通知ID */
    private Long noticeId;

    /** 通知标题 */
    @Excel(name = "通知标题")
    private String noticeTitle;

    /** 机构ID */
    private Long orgId;

    /** 机构名称 */
    @Excel(name = "机构名称")
    private String orgName;

    /** 接收人 */
    @Excel(name = "接收人")
    private String receiver;

    /** 阅读状态（0未读 1已读） */
    @Excel(name = "阅读状态", readConverterExp = "0=未读,1=已读")
    private String readStatus;

    /** 阅读时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "阅读时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date readTime;

    /** 回执状态（0待回执 1已回执 2逾期 3无需回执） */
    @Excel(name = "回执状态", readConverterExp = "0=待回执,1=已回执,2=逾期,3=无需回执")
    private String receiptStatus;

    /** 回执时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "回执时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date receiptTime;

    /** 回执内容 */
    @Excel(name = "回执内容")
    private String receiptContent;

    /** 催办次数 */
    @Excel(name = "催办次数", cellType = ColumnType.NUMERIC)
    private Integer urgeCount;

    /** 最近催办时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "最近催办时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date lastUrgeTime;

    public Long getReceiptId()
    {
        return receiptId;
    }

    public void setReceiptId(Long receiptId)
    {
        this.receiptId = receiptId;
    }

    @NotNull(message = "通知不能为空")
    public Long getNoticeId()
    {
        return noticeId;
    }

    public void setNoticeId(Long noticeId)
    {
        this.noticeId = noticeId;
    }

    public String getNoticeTitle()
    {
        return noticeTitle;
    }

    public void setNoticeTitle(String noticeTitle)
    {
        this.noticeTitle = noticeTitle;
    }

    @NotNull(message = "机构不能为空")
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

    public String getReceiver()
    {
        return receiver;
    }

    public void setReceiver(String receiver)
    {
        this.receiver = receiver;
    }

    public String getReadStatus()
    {
        return readStatus;
    }

    public void setReadStatus(String readStatus)
    {
        this.readStatus = readStatus;
    }

    public Date getReadTime()
    {
        return readTime;
    }

    public void setReadTime(Date readTime)
    {
        this.readTime = readTime;
    }

    public String getReceiptStatus()
    {
        return receiptStatus;
    }

    public void setReceiptStatus(String receiptStatus)
    {
        this.receiptStatus = receiptStatus;
    }

    public Date getReceiptTime()
    {
        return receiptTime;
    }

    public void setReceiptTime(Date receiptTime)
    {
        this.receiptTime = receiptTime;
    }

    public String getReceiptContent()
    {
        return receiptContent;
    }

    public void setReceiptContent(String receiptContent)
    {
        this.receiptContent = receiptContent;
    }

    public Integer getUrgeCount()
    {
        return urgeCount;
    }

    public void setUrgeCount(Integer urgeCount)
    {
        this.urgeCount = urgeCount;
    }

    public Date getLastUrgeTime()
    {
        return lastUrgeTime;
    }

    public void setLastUrgeTime(Date lastUrgeTime)
    {
        this.lastUrgeTime = lastUrgeTime;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("receiptId", getReceiptId())
                .append("noticeId", getNoticeId())
                .append("noticeTitle", getNoticeTitle())
                .append("orgId", getOrgId())
                .append("orgName", getOrgName())
                .append("receiver", getReceiver())
                .append("readStatus", getReadStatus())
                .append("readTime", getReadTime())
                .append("receiptStatus", getReceiptStatus())
                .append("receiptTime", getReceiptTime())
                .append("receiptContent", getReceiptContent())
                .append("urgeCount", getUrgeCount())
                .append("lastUrgeTime", getLastUrgeTime())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}
