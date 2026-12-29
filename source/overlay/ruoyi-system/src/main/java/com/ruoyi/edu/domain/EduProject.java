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
 * 教研项目 edu_project
 *
 * @author ruoyi
 */
public class EduProject extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 项目ID */
    @Excel(name = "项目ID", cellType = ColumnType.NUMERIC)
    private Long projectId;

    /** 项目名称 */
    @Excel(name = "项目名称")
    private String projectName;

    /** 项目类型 */
    @Excel(name = "项目类型", readConverterExp = "1=教改项目,2=课程建设,3=教材建设,4=教学成果奖,5=其他")
    private String projectType;

    /** 级别 */
    @Excel(name = "项目级别", readConverterExp = "1=校级,2=省级,3=国家级,4=其他")
    private String projectLevel;

    /** 所属机构ID */
    private Long orgId;

    /** 所属机构 */
    @Excel(name = "所属机构")
    private String orgName;

    /** 负责人 */
    @Excel(name = "负责人")
    private String leader;

    /** 联系方式 */
    @Excel(name = "联系方式")
    private String contactPhone;

    /** 立项年度 */
    @Excel(name = "立项年度")
    private String projectYear;

    /** 立项日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "立项日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date startDate;

    /** 计划结项日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "计划结项日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date planEndDate;

    /** 关联申报批次ID */
    private Long sourceBatchId;

    /** 关联申报批次 */
    @Excel(name = "关联申报批次")
    private String sourceBatchTitle;

    /** 项目状态（0储备 1已立项 2在研 3中期检查 4已结项 5终止） */
    @Excel(name = "项目状态", readConverterExp = "0=储备,1=已立项,2=在研,3=中期检查,4=已结项,5=终止")
    private String status;

    /** 成果摘要 */
    @Excel(name = "成果摘要")
    private String achievementSummary;

    /** 档案编号 */
    @Excel(name = "档案编号")
    private String archiveCode;

    public Long getProjectId()
    {
        return projectId;
    }

    public void setProjectId(Long projectId)
    {
        this.projectId = projectId;
    }

    @NotBlank(message = "项目名称不能为空")
    public String getProjectName()
    {
        return projectName;
    }

    public void setProjectName(String projectName)
    {
        this.projectName = projectName;
    }

    @NotBlank(message = "项目类型不能为空")
    public String getProjectType()
    {
        return projectType;
    }

    public void setProjectType(String projectType)
    {
        this.projectType = projectType;
    }

    public String getProjectLevel()
    {
        return projectLevel;
    }

    public void setProjectLevel(String projectLevel)
    {
        this.projectLevel = projectLevel;
    }

    @NotNull(message = "所属机构不能为空")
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

    @NotBlank(message = "负责人不能为空")
    public String getLeader()
    {
        return leader;
    }

    public void setLeader(String leader)
    {
        this.leader = leader;
    }

    public String getContactPhone()
    {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone)
    {
        this.contactPhone = contactPhone;
    }

    public String getProjectYear()
    {
        return projectYear;
    }

    public void setProjectYear(String projectYear)
    {
        this.projectYear = projectYear;
    }

    public Date getStartDate()
    {
        return startDate;
    }

    public void setStartDate(Date startDate)
    {
        this.startDate = startDate;
    }

    public Date getPlanEndDate()
    {
        return planEndDate;
    }

    public void setPlanEndDate(Date planEndDate)
    {
        this.planEndDate = planEndDate;
    }

    public Long getSourceBatchId()
    {
        return sourceBatchId;
    }

    public void setSourceBatchId(Long sourceBatchId)
    {
        this.sourceBatchId = sourceBatchId;
    }

    public String getSourceBatchTitle()
    {
        return sourceBatchTitle;
    }

    public void setSourceBatchTitle(String sourceBatchTitle)
    {
        this.sourceBatchTitle = sourceBatchTitle;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getAchievementSummary()
    {
        return achievementSummary;
    }

    public void setAchievementSummary(String achievementSummary)
    {
        this.achievementSummary = achievementSummary;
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
                .append("projectId", getProjectId())
                .append("projectName", getProjectName())
                .append("projectType", getProjectType())
                .append("projectLevel", getProjectLevel())
                .append("orgId", getOrgId())
                .append("orgName", getOrgName())
                .append("leader", getLeader())
                .append("contactPhone", getContactPhone())
                .append("projectYear", getProjectYear())
                .append("startDate", getStartDate())
                .append("planEndDate", getPlanEndDate())
                .append("sourceBatchId", getSourceBatchId())
                .append("sourceBatchTitle", getSourceBatchTitle())
                .append("status", getStatus())
                .append("achievementSummary", getAchievementSummary())
                .append("archiveCode", getArchiveCode())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}
