package com.ruoyi.edu.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 材料申报批次 edu_material_batch
 *
 * @author ruoyi
 */
public class EduMaterialBatch extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 批次ID */
    @Excel(name = "批次ID", cellType = ColumnType.NUMERIC)
    private Long batchId;

    /** 申报标题 */
    @Excel(name = "申报标题")
    private String batchTitle;

    /** 申报类别 */
    @Excel(name = "申报类别", readConverterExp = "1=教改项目,2=教学成果奖,3=教材建设,4=课程建设,5=其他材料")
    private String batchType;

    /** 开放时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "开放时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /** 截止时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "截止时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 材料清单 */
    @Excel(name = "材料清单")
    private String requiredItems;

    /** 模板地址 */
    @Excel(name = "模板地址")
    private String templateUrl;

    /** 预审规则说明 */
    private String precheckRule;

    /** 状态（0开放 1关闭） */
    @Excel(name = "状态", readConverterExp = "0=开放,1=关闭")
    private String status;

    public Long getBatchId()
    {
        return batchId;
    }

    public void setBatchId(Long batchId)
    {
        this.batchId = batchId;
    }

    @NotBlank(message = "申报标题不能为空")
    @Size(min = 0, max = 150, message = "申报标题长度不能超过150个字符")
    public String getBatchTitle()
    {
        return batchTitle;
    }

    public void setBatchTitle(String batchTitle)
    {
        this.batchTitle = batchTitle;
    }

    @NotBlank(message = "申报类别不能为空")
    public String getBatchType()
    {
        return batchType;
    }

    public void setBatchType(String batchType)
    {
        this.batchType = batchType;
    }

    @NotNull(message = "开放时间不能为空")
    public Date getStartTime()
    {
        return startTime;
    }

    public void setStartTime(Date startTime)
    {
        this.startTime = startTime;
    }

    @NotNull(message = "截止时间不能为空")
    public Date getEndTime()
    {
        return endTime;
    }

    public void setEndTime(Date endTime)
    {
        this.endTime = endTime;
    }

    @NotBlank(message = "材料清单不能为空")
    public String getRequiredItems()
    {
        return requiredItems;
    }

    public void setRequiredItems(String requiredItems)
    {
        this.requiredItems = requiredItems;
    }

    public String getTemplateUrl()
    {
        return templateUrl;
    }

    public void setTemplateUrl(String templateUrl)
    {
        this.templateUrl = templateUrl;
    }

    public String getPrecheckRule()
    {
        return precheckRule;
    }

    public void setPrecheckRule(String precheckRule)
    {
        this.precheckRule = precheckRule;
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
                .append("batchId", getBatchId())
                .append("batchTitle", getBatchTitle())
                .append("batchType", getBatchType())
                .append("startTime", getStartTime())
                .append("endTime", getEndTime())
                .append("requiredItems", getRequiredItems())
                .append("templateUrl", getTemplateUrl())
                .append("precheckRule", getPrecheckRule())
                .append("status", getStatus())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}
