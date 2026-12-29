package com.ruoyi.edu.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 机构联系人及对接账号 edu_org_contact
 *
 * @author ruoyi
 */
public class EduOrgContact extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 联系人ID */
    @Excel(name = "联系人ID", cellType = ColumnType.NUMERIC)
    private Long contactId;

    /** 机构ID */
    private Long orgId;

    /** 机构名称 */
    @Excel(name = "所属机构")
    private String orgName;

    /** 联系人姓名 */
    @Excel(name = "联系人姓名")
    private String contactName;

    /** 职务 */
    @Excel(name = "职务")
    private String duty;

    /** 手机号 */
    @Excel(name = "手机号")
    private String mobile;

    /** 邮箱 */
    @Excel(name = "邮箱")
    private String email;

    /** 是否材料对接人（Y是 N否） */
    @Excel(name = "材料对接人", readConverterExp = "Y=是,N=否")
    private String materialAdmin;

    /** 绑定登录账号 */
    @Excel(name = "绑定登录账号")
    private String loginName;

    /** 状态（0正常 1停用） */
    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    public Long getContactId()
    {
        return contactId;
    }

    public void setContactId(Long contactId)
    {
        this.contactId = contactId;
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

    @NotBlank(message = "联系人姓名不能为空")
    @Size(min = 0, max = 50, message = "联系人姓名长度不能超过50个字符")
    public String getContactName()
    {
        return contactName;
    }

    public void setContactName(String contactName)
    {
        this.contactName = contactName;
    }

    public String getDuty()
    {
        return duty;
    }

    public void setDuty(String duty)
    {
        this.duty = duty;
    }

    public String getMobile()
    {
        return mobile;
    }

    public void setMobile(String mobile)
    {
        this.mobile = mobile;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public String getMaterialAdmin()
    {
        return materialAdmin;
    }

    public void setMaterialAdmin(String materialAdmin)
    {
        this.materialAdmin = materialAdmin;
    }

    public String getLoginName()
    {
        return loginName;
    }

    public void setLoginName(String loginName)
    {
        this.loginName = loginName;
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
                .append("contactId", getContactId())
                .append("orgId", getOrgId())
                .append("orgName", getOrgName())
                .append("contactName", getContactName())
                .append("duty", getDuty())
                .append("mobile", getMobile())
                .append("email", getEmail())
                .append("materialAdmin", getMaterialAdmin())
                .append("loginName", getLoginName())
                .append("status", getStatus())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}
