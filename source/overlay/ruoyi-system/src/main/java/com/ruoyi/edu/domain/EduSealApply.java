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
 * 教务处用印申请 edu_seal_apply
 *
 * @author ruoyi
 */
public class EduSealApply extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 申请ID */
    @Excel(name = "申请ID", cellType = ColumnType.NUMERIC)
    private Long applyId;

    /** 申请标题 */
    @Excel(name = "申请标题")
    private String applyTitle;

    /** 申请机构ID */
    private Long orgId;

    /** 申请机构 */
    @Excel(name = "申请机构")
    private String orgName;

    /** 申请人 */
    @Excel(name = "申请人")
    private String applicant;

    /** 联系方式 */
    @Excel(name = "联系方式")
    private String contactPhone;

    /** 用印类型 */
    @Excel(name = "用印类型", readConverterExp = "1=教务处公章,2=教务处证明章,3=其他")
    private String sealType;

    /** 用印事由 */
    @Excel(name = "用印事由")
    private String useReason;

    /** 接收单位/抬头 */
    @Excel(name = "接收单位")
    private String receiveUnit;

    /** 办理事项 */
    @Excel(name = "办理事项")
    private String handleItem;

    /** 材料名称 */
    @Excel(name = "材料名称")
    private String materialName;

    /** 份数 */
    @Excel(name = "份数", cellType = ColumnType.NUMERIC)
    private Integer copies;

    /** 用途说明 */
    @Excel(name = "用途说明")
    private String purposeDesc;

    /** 介绍信编号 */
    @Excel(name = "介绍信编号")
    private String letterCode;

    /** 介绍信正文 */
    @Excel(name = "介绍信正文")
    private String letterContent;

    /** 介绍信生成时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "介绍信生成时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date letterGenerateTime;

    /** 有效期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "有效期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date validUntil;

    /** 文件登记地址 */
    @Excel(name = "文件登记地址")
    private String materialUrl;

    /** 介绍信预览地址 */
    @Excel(name = "介绍信预览地址")
    private String reportUrl;

    /** 申请时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "申请时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date applyTime;

    /** 审核状态（0草稿 1待审核 2退回修改 3审核通过 4已领取/已办理） */
    @Excel(name = "审核状态", readConverterExp = "0=草稿,1=待审核,2=退回修改,3=审核通过,4=已领取/已办理")
    private String auditStatus;

    /** 审核人 */
    @Excel(name = "审核人")
    private String auditBy;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date auditTime;

    /** 退回原因 */
    @Excel(name = "退回原因")
    private String returnReason;

    /** 用印管理员 */
    @Excel(name = "用印管理员")
    private String sealManager;

    /** 领取/办理时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "领取/办理时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date sealTime;

    /** 领取/办理时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "领取/办理时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date pickupTime;

    public Long getApplyId()
    {
        return applyId;
    }

    public void setApplyId(Long applyId)
    {
        this.applyId = applyId;
    }

    @NotBlank(message = "申请标题不能为空")
    public String getApplyTitle()
    {
        return applyTitle;
    }

    public void setApplyTitle(String applyTitle)
    {
        this.applyTitle = applyTitle;
    }

    @NotNull(message = "申请机构不能为空")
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

    @NotBlank(message = "申请人不能为空")
    public String getApplicant()
    {
        return applicant;
    }

    public void setApplicant(String applicant)
    {
        this.applicant = applicant;
    }

    public String getContactPhone()
    {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone)
    {
        this.contactPhone = contactPhone;
    }

    @NotBlank(message = "用印类型不能为空")
    public String getSealType()
    {
        return sealType;
    }

    public void setSealType(String sealType)
    {
        this.sealType = sealType;
    }

    @NotBlank(message = "用印事由不能为空")
    public String getUseReason()
    {
        return useReason;
    }

    public void setUseReason(String useReason)
    {
        this.useReason = useReason;
    }

    @NotBlank(message = "接收单位不能为空")
    public String getReceiveUnit()
    {
        return receiveUnit;
    }

    public void setReceiveUnit(String receiveUnit)
    {
        this.receiveUnit = receiveUnit;
    }

    @NotBlank(message = "办理事项不能为空")
    public String getHandleItem()
    {
        return handleItem;
    }

    public void setHandleItem(String handleItem)
    {
        this.handleItem = handleItem;
    }

    @NotBlank(message = "材料名称不能为空")
    public String getMaterialName()
    {
        return materialName;
    }

    public void setMaterialName(String materialName)
    {
        this.materialName = materialName;
    }

    @NotNull(message = "份数不能为空")
    public Integer getCopies()
    {
        return copies;
    }

    public void setCopies(Integer copies)
    {
        this.copies = copies;
    }

    public String getPurposeDesc()
    {
        return purposeDesc;
    }

    public void setPurposeDesc(String purposeDesc)
    {
        this.purposeDesc = purposeDesc;
    }

    public String getLetterCode()
    {
        return letterCode;
    }

    public void setLetterCode(String letterCode)
    {
        this.letterCode = letterCode;
    }

    public String getLetterContent()
    {
        return letterContent;
    }

    public void setLetterContent(String letterContent)
    {
        this.letterContent = letterContent;
    }

    public Date getLetterGenerateTime()
    {
        return letterGenerateTime;
    }

    public void setLetterGenerateTime(Date letterGenerateTime)
    {
        this.letterGenerateTime = letterGenerateTime;
    }

    public Date getValidUntil()
    {
        return validUntil;
    }

    public void setValidUntil(Date validUntil)
    {
        this.validUntil = validUntil;
    }

    public String getMaterialUrl()
    {
        return materialUrl;
    }

    public void setMaterialUrl(String materialUrl)
    {
        this.materialUrl = materialUrl;
    }

    public String getReportUrl()
    {
        return reportUrl;
    }

    public void setReportUrl(String reportUrl)
    {
        this.reportUrl = reportUrl;
    }

    public Date getApplyTime()
    {
        return applyTime;
    }

    public void setApplyTime(Date applyTime)
    {
        this.applyTime = applyTime;
    }

    public String getAuditStatus()
    {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus)
    {
        this.auditStatus = auditStatus;
    }

    public String getAuditBy()
    {
        return auditBy;
    }

    public void setAuditBy(String auditBy)
    {
        this.auditBy = auditBy;
    }

    public Date getAuditTime()
    {
        return auditTime;
    }

    public void setAuditTime(Date auditTime)
    {
        this.auditTime = auditTime;
    }

    public String getReturnReason()
    {
        return returnReason;
    }

    public void setReturnReason(String returnReason)
    {
        this.returnReason = returnReason;
    }

    public String getSealManager()
    {
        return sealManager;
    }

    public void setSealManager(String sealManager)
    {
        this.sealManager = sealManager;
    }

    public Date getSealTime()
    {
        return sealTime;
    }

    public void setSealTime(Date sealTime)
    {
        this.sealTime = sealTime;
    }

    public Date getPickupTime()
    {
        return pickupTime;
    }

    public void setPickupTime(Date pickupTime)
    {
        this.pickupTime = pickupTime;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("applyId", getApplyId())
                .append("applyTitle", getApplyTitle())
                .append("orgId", getOrgId())
                .append("orgName", getOrgName())
                .append("applicant", getApplicant())
                .append("contactPhone", getContactPhone())
                .append("sealType", getSealType())
                .append("useReason", getUseReason())
                .append("receiveUnit", getReceiveUnit())
                .append("handleItem", getHandleItem())
                .append("materialName", getMaterialName())
                .append("copies", getCopies())
                .append("purposeDesc", getPurposeDesc())
                .append("letterCode", getLetterCode())
                .append("letterContent", getLetterContent())
                .append("letterGenerateTime", getLetterGenerateTime())
                .append("validUntil", getValidUntil())
                .append("materialUrl", getMaterialUrl())
                .append("reportUrl", getReportUrl())
                .append("applyTime", getApplyTime())
                .append("auditStatus", getAuditStatus())
                .append("auditBy", getAuditBy())
                .append("auditTime", getAuditTime())
                .append("returnReason", getReturnReason())
                .append("sealManager", getSealManager())
                .append("sealTime", getSealTime())
                .append("pickupTime", getPickupTime())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}
