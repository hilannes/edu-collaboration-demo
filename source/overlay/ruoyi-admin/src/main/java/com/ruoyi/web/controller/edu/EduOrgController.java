package com.ruoyi.web.controller.edu;

import java.util.List;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.edu.domain.EduOrg;
import com.ruoyi.edu.service.IEduOrgService;

/**
 * 教学科研机构操作处理
 *
 * @author ruoyi
 */
@Controller
@RequestMapping("/edu/org")
public class EduOrgController extends BaseController
{
    private String prefix = "edu/org";

    @Autowired
    private IEduOrgService eduOrgService;

    @RequiresPermissions("edu:org:view")
    @GetMapping()
    public String org()
    {
        return prefix + "/org";
    }

    @RequiresPermissions("edu:org:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(EduOrg eduOrg)
    {
        startPage();
        List<EduOrg> list = eduOrgService.selectEduOrgList(eduOrg);
        return getDataTable(list);
    }

    @Log(title = "机构管理", businessType = BusinessType.EXPORT)
    @RequiresPermissions("edu:org:export")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(EduOrg eduOrg)
    {
        List<EduOrg> list = eduOrgService.selectEduOrgList(eduOrg);
        ExcelUtil<EduOrg> util = new ExcelUtil<EduOrg>(EduOrg.class);
        return util.exportExcel(list, "教学科研机构数据");
    }

    @RequiresPermissions("edu:org:remove")
    @Log(title = "机构管理", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(eduOrgService.deleteEduOrgByIds(ids));
    }

    @RequiresPermissions("edu:org:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    @RequiresPermissions("edu:org:add")
    @Log(title = "机构管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated EduOrg eduOrg)
    {
        if (!eduOrgService.checkOrgNameUnique(eduOrg))
        {
            return error("新增机构'" + eduOrg.getOrgName() + "'失败，机构名称已存在");
        }
        eduOrg.setCreateBy(getLoginName());
        return toAjax(eduOrgService.insertEduOrg(eduOrg));
    }

    @RequiresPermissions("edu:org:edit")
    @GetMapping("/edit/{orgId}")
    public String edit(@PathVariable("orgId") Long orgId, ModelMap mmap)
    {
        mmap.put("eduOrg", eduOrgService.selectEduOrgById(orgId));
        return prefix + "/edit";
    }

    @RequiresPermissions("edu:org:edit")
    @Log(title = "机构管理", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated EduOrg eduOrg)
    {
        if (!eduOrgService.checkOrgNameUnique(eduOrg))
        {
            return error("修改机构'" + eduOrg.getOrgName() + "'失败，机构名称已存在");
        }
        eduOrg.setUpdateBy(getLoginName());
        return toAjax(eduOrgService.updateEduOrg(eduOrg));
    }

    @PostMapping("/checkOrgNameUnique")
    @ResponseBody
    public boolean checkOrgNameUnique(EduOrg eduOrg)
    {
        return eduOrgService.checkOrgNameUnique(eduOrg);
    }
}
