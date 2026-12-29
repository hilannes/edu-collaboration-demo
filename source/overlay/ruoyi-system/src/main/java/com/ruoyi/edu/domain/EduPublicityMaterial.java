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
 * 教学宣传素材 edu_publicity_material
 *
 * @author ruoyi
 */
public class EduPublicityMaterial extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 素材ID */
    @Excel(name = "素材ID", cellType = ColumnType.NUMERIC)
    private Long materialId;

    /** 素材标题 */
    @Excel(name = "素材标题")
    private String materialTitle;

    /** 素材类型 */
    @Excel(name = "素材类型", readConverterExp = "1=图片,2=视频,3=文稿,4=新闻稿,5=海报,6=其他")
    private String materialType;

    /** 所属机构ID */
    private Long orgId;

    /** 所属机构 */
    @Excel(name = "所属机构")
    private String orgName;

    /** 关联项目ID */
    private Long projectId;

    /** 关联项目 */
    @Excel(name = "关联项目")
    private String projectName;

    /** 采集日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "采集日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date collectDate;

    /** 负责人 */
    @Excel(name = "负责人")
    private String owner;

    /** 素材地址 */
    @Excel(name = "素材地址")
    private String materialUrl;

    /** 发布渠道 */
    @Excel(name = "发布渠道")
    private String publishChannel;

    /** 发布地址 */
    @Excel(name = "发布地址")
    private String publishUrl;

    /** 发布日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "发布日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publishDate;

    /** 状态（0采集中 1待审核 2已通过 3退回修改 4已发布 5已归档） */
    @Excel(name = "状态", readConverterExp = "0=采集中,1=待审核,2=已通过,3=退回修改,4=已发布,5=已归档")
    private String status;

    /** 关联档案编号 */
    @Excel(name = "关联档案编号")
    private String archiveCode;

    /** 关键词 */
    @Excel(name = "关键词")
    private String keywords;

    public Long getMaterialId()
    {
        return materialId;
    }

    public void setMaterialId(Long materialId)
    {
        this.materialId = materialId;
    }

    @NotBlank(message = "素材标题不能为空")
    public String getMaterialTitle()
    {
        return materialTitle;
    }

    public void setMaterialTitle(String materialTitle)
    {
        this.materialTitle = materialTitle;
    }

    @NotBlank(message = "素材类型不能为空")
    public String getMaterialType()
    {
        return materialType;
    }

    public void setMaterialType(String materialType)
    {
        this.materialType = materialType;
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

    public Long getProjectId()
    {
        return projectId;
    }

    public void setProjectId(Long projectId)
    {
        this.projectId = projectId;
    }

    public String getProjectName()
    {
        return projectName;
    }

    public void setProjectName(String projectName)
    {
        this.projectName = projectName;
    }

    public Date getCollectDate()
    {
        return collectDate;
    }

    public void setCollectDate(Date collectDate)
    {
        this.collectDate = collectDate;
    }

    public String getOwner()
    {
        return owner;
    }

    public void setOwner(String owner)
    {
        this.owner = owner;
    }

    public String getMaterialUrl()
    {
        return materialUrl;
    }

    public void setMaterialUrl(String materialUrl)
    {
        this.materialUrl = materialUrl;
    }

    public String getPublishChannel()
    {
        return publishChannel;
    }

    public void setPublishChannel(String publishChannel)
    {
        this.publishChannel = publishChannel;
    }

    public String getPublishUrl()
    {
        return publishUrl;
    }

    public void setPublishUrl(String publishUrl)
    {
        this.publishUrl = publishUrl;
    }

    public Date getPublishDate()
    {
        return publishDate;
    }

    public void setPublishDate(Date publishDate)
    {
        this.publishDate = publishDate;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getArchiveCode()
    {
        return archiveCode;
    }

    public void setArchiveCode(String archiveCode)
    {
        this.archiveCode = archiveCode;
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
                .append("materialId", getMaterialId())
                .append("materialTitle", getMaterialTitle())
                .append("materialType", getMaterialType())
                .append("orgId", getOrgId())
                .append("orgName", getOrgName())
                .append("projectId", getProjectId())
                .append("projectName", getProjectName())
                .append("collectDate", getCollectDate())
                .append("owner", getOwner())
                .append("materialUrl", getMaterialUrl())
                .append("publishChannel", getPublishChannel())
                .append("publishUrl", getPublishUrl())
                .append("publishDate", getPublishDate())
                .append("status", getStatus())
                .append("archiveCode", getArchiveCode())
                .append("keywords", getKeywords())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}
