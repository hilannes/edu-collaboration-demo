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
 * 材料提交记录 edu_material_submission
 *
 * @author ruoyi
 */
public class EduMaterialSubmission extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 提交ID */
    @Excel(name = "提交ID", cellType = ColumnType.NUMERIC)
    private Long submissionId;

    /** 批次ID */
    private Long batchId;

    /** 批次标题 */
    @Excel(name = "申报批次")
    private String batchTitle;

    /** 机构ID */
    private Long orgId;

    /** 机构名称 */
    @Excel(name = "提交机构")
    private String orgName;

    /** 提交人 */
    @Excel(name = "提交人")
    private String submitter;

    /** 联系方式 */
    @Excel(name = "联系方式")
    private String contactPhone;

    /** 文件数量 */
    @Excel(name = "文件数量", cellType = ColumnType.NUMERIC)
    private Integer fileCount;

    /** 文件登记地址 */
    @Excel(name = "文件登记地址")
    private String attachmentUrl;

    /** 提交时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "提交时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date submitTime;

    /** 预审状态（0未预审 1通过 2异常） */
    @Excel(name = "预审状态", readConverterExp = "0=未预审,1=通过,2=异常")
    private String precheckStatus;

    /** 预审结果 */
    @Excel(name = "预审结果")
    private String precheckResult;

    /** 审核状态（0待提交 1待审核 2退回修改 3审核通过 4已归档） */
    @Excel(name = "审核状态", readConverterExp = "0=待提交,1=待审核,2=退回修改,3=审核通过,4=已归档")
    private String auditStatus;

    /** 退回原因 */
    @Excel(name = "退回原因")
    private String returnReason;

    /** 归档编号 */
    @Excel(name = "归档编号")
    private String archiveCode;

    public Long getSubmissionId()
    {
        return submissionId;
    }

    public void setSubmissionId(Long submissionId)
    {
        this.submissionId = submissionId;
    }

    @NotNull(message = "申报批次不能为空")
    public Long getBatchId()
    {
        return batchId;
    }

    public void setBatchId(Long batchId)
    {
        this.batchId = batchId;
    }

    public String getBatchTitle()
    {
        return batchTitle;
    }

    public void setBatchTitle(String batchTitle)
    {
        this.batchTitle = batchTitle;
    }

    @NotNull(message = "提交机构不能为空")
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

    public String getSubmitter()
    {
        return submitter;
    }

    public void setSubmitter(String submitter)
    {
        this.submitter = submitter;
    }

    public String getContactPhone()
    {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone)
    {
        this.contactPhone = contactPhone;
    }

    public Integer getFileCount()
    {
        return fileCount;
    }

    public void setFileCount(Integer fileCount)
    {
        this.fileCount = fileCount;
    }

    public String getAttachmentUrl()
    {
        return attachmentUrl;
    }

    public void setAttachmentUrl(String attachmentUrl)
    {
        this.attachmentUrl = attachmentUrl;
    }

    public Date getSubmitTime()
    {
        return submitTime;
    }

    public void setSubmitTime(Date submitTime)
    {
        this.submitTime = submitTime;
    }

    public String getPrecheckStatus()
    {
        return precheckStatus;
    }

    public void setPrecheckStatus(String precheckStatus)
    {
        this.precheckStatus = precheckStatus;
    }

    public String getPrecheckResult()
    {
        return precheckResult;
    }

    public void setPrecheckResult(String precheckResult)
    {
        this.precheckResult = precheckResult;
    }

    public String getAuditStatus()
    {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus)
    {
        this.auditStatus = auditStatus;
    }

    public String getReturnReason()
    {
        return returnReason;
    }

    public void setReturnReason(String returnReason)
    {
        this.returnReason = returnReason;
    }

    public String getArchiveCode()
    {
        return archiveCode;
    }

    public void setArchiveCode(String archiveCode)
    {
        this.archiveCode = archiveCode;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("submissionId", getSubmissionId())
                .append("batchId", getBatchId())
                .append("batchTitle", getBatchTitle())
                .append("orgId", getOrgId())
                .append("orgName", getOrgName())
                .append("submitter", getSubmitter())
                .append("contactPhone", getContactPhone())
                .append("fileCount", getFileCount())
                .append("attachmentUrl", getAttachmentUrl())
                .append("submitTime", getSubmitTime())
                .append("precheckStatus", getPrecheckStatus())
                .append("precheckResult", getPrecheckResult())
                .append("auditStatus", getAuditStatus())
                .append("returnReason", getReturnReason())
                .append("archiveCode", getArchiveCode())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}
