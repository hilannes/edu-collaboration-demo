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
import com.ruoyi.edu.domain.EduOrgContact;
import com.ruoyi.edu.service.IEduOrgContactService;
import com.ruoyi.edu.service.IEduOrgService;

/**
 * 机构联系人及对接账号操作处理
 *
 * @author ruoyi
 */
@Controller
@RequestMapping("/edu/contact")
public class EduOrgContactController extends BaseController
{
    private String prefix = "edu/contact";

    @Autowired
    private IEduOrgContactService eduOrgContactService;

    @Autowired
    private IEduOrgService eduOrgService;

    @RequiresPermissions("edu:contact:view")
    @GetMapping()
    public String contact(ModelMap mmap)
    {
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        return prefix + "/contact";
    }

    @RequiresPermissions("edu:contact:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(EduOrgContact eduOrgContact)
    {
        startPage();
        List<EduOrgContact> list = eduOrgContactService.selectEduOrgContactList(eduOrgContact);
        return getDataTable(list);
    }

    @Log(title = "机构联系人", businessType = BusinessType.EXPORT)
    @RequiresPermissions("edu:contact:export")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(EduOrgContact eduOrgContact)
    {
        List<EduOrgContact> list = eduOrgContactService.selectEduOrgContactList(eduOrgContact);
        ExcelUtil<EduOrgContact> util = new ExcelUtil<EduOrgContact>(EduOrgContact.class);
        return util.exportExcel(list, "机构联系人数据");
    }

    @RequiresPermissions("edu:contact:remove")
    @Log(title = "机构联系人", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(eduOrgContactService.deleteEduOrgContactByIds(ids));
    }

    @RequiresPermissions("edu:contact:add")
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        return prefix + "/add";
    }

    @RequiresPermissions("edu:contact:add")
    @Log(title = "机构联系人", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated EduOrgContact eduOrgContact)
    {
        eduOrgContact.setCreateBy(getLoginName());
        return toAjax(eduOrgContactService.insertEduOrgContact(eduOrgContact));
    }

    @RequiresPermissions("edu:contact:edit")
    @GetMapping("/edit/{contactId}")
    public String edit(@PathVariable("contactId") Long contactId, ModelMap mmap)
    {
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        mmap.put("contact", eduOrgContactService.selectEduOrgContactById(contactId));
        return prefix + "/edit";
    }

    @RequiresPermissions("edu:contact:edit")
    @Log(title = "机构联系人", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated EduOrgContact eduOrgContact)
    {
        eduOrgContact.setUpdateBy(getLoginName());
        return toAjax(eduOrgContactService.updateEduOrgContact(eduOrgContact));
    }
}
