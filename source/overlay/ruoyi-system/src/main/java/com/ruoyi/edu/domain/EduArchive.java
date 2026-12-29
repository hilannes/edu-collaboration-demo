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
 * 教务处资料档案 edu_archive
 *
 * @author ruoyi
 */
public class EduArchive extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 档案ID */
    @Excel(name = "档案ID", cellType = ColumnType.NUMERIC)
    private Long archiveId;

    /** 档案名称 */
    @Excel(name = "档案名称")
    private String archiveTitle;

    /** 档案类型 */
    @Excel(name = "档案类型", readConverterExp = "1=申报材料,2=会议资料,3=用印材料,4=项目成果,5=通知附件,6=其他")
    private String archiveType;

    /** 来源业务 */
    @Excel(name = "来源业务", readConverterExp = "1=材料申报,2=用印申请,3=会议活动,4=项目管理,5=通知回执,6=手工登记")
    private String sourceType;

    /** 来源业务ID */
    @Excel(name = "来源业务ID", cellType = ColumnType.NUMERIC)
    private Long sourceId;

    /** 所属机构ID */
    private Long orgId;

    /** 所属机构 */
    @Excel(name = "所属机构")
    private String orgName;

    /** 年度 */
    @Excel(name = "年度")
    private String archiveYear;

    /** 档案编号 */
    @Excel(name = "档案编号")
    private String archiveCode;

    /** 文件地址 */
    @Excel(name = "文件地址")
    private String fileUrl;

    /** 保管位置 */
    @Excel(name = "保管位置")
    private String storageLocation;

    /** 归档时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "归档时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date archiveTime;

    /** 归档状态（0待整理 1已归档 2需补充 3已借阅） */
    @Excel(name = "归档状态", readConverterExp = "0=待整理,1=已归档,2=需补充,3=已借阅")
    private String status;

    /** 关键词 */
    @Excel(name = "关键词")
    private String keywords;

    public Long getArchiveId()
    {
        return archiveId;
    }

    public void setArchiveId(Long archiveId)
    {
        this.archiveId = archiveId;
    }

    @NotBlank(message = "档案名称不能为空")
    public String getArchiveTitle()
    {
        return archiveTitle;
    }

    public void setArchiveTitle(String archiveTitle)
    {
        this.archiveTitle = archiveTitle;
    }

    @NotBlank(message = "档案类型不能为空")
    public String getArchiveType()
    {
        return archiveType;
    }

    public void setArchiveType(String archiveType)
    {
        this.archiveType = archiveType;
    }

    @NotBlank(message = "来源业务不能为空")
    public String getSourceType()
    {
        return sourceType;
    }

    public void setSourceType(String sourceType)
    {
        this.sourceType = sourceType;
    }

    public Long getSourceId()
    {
        return sourceId;
    }

    public void setSourceId(Long sourceId)
    {
        this.sourceId = sourceId;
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

    public String getArchiveYear()
    {
        return archiveYear;
    }

    public void setArchiveYear(String archiveYear)
    {
        this.archiveYear = archiveYear;
    }

    public String getArchiveCode()
    {
        return archiveCode;
    }

    public void setArchiveCode(String archiveCode)
    {
        this.archiveCode = archiveCode;
    }

    public String getFileUrl()
    {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl)
    {
        this.fileUrl = fileUrl;
    }

    public String getStorageLocation()
    {
        return storageLocation;
    }

    public void setStorageLocation(String storageLocation)
    {
        this.storageLocation = storageLocation;
    }

    public Date getArchiveTime()
    {
        return archiveTime;
    }

    public void setArchiveTime(Date archiveTime)
    {
        this.archiveTime = archiveTime;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getKeywords()
    {
        return keywords;
    }

    public void setKeywords(String keywords)
    {
        this.keywords = keywords;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("archiveId", getArchiveId())
                .append("archiveTitle", getArchiveTitle())
                .append("archiveType", getArchiveType())
                .append("sourceType", getSourceType())
                .append("sourceId", getSourceId())
                .append("orgId", getOrgId())
                .append("orgName", getOrgName())
                .append("archiveYear", getArchiveYear())
                .append("archiveCode", getArchiveCode())
                .append("fileUrl", getFileUrl())
                .append("storageLocation", getStorageLocation())
                .append("archiveTime", getArchiveTime())
                .append("status", getStatus())
                .append("keywords", getKeywords())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}
