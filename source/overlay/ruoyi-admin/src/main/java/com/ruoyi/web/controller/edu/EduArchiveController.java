package com.ruoyi.web.controller.edu;

import java.util.List;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.edu.domain.EduArchive;
import com.ruoyi.edu.service.IEduArchiveService;
import com.ruoyi.edu.service.IEduOrgService;

/**
 * 教务处资料档案操作处理
 *
 * @author ruoyi
 */
@Controller
@RequestMapping("/edu/archive")
public class EduArchiveController extends BaseController
{
    private String prefix = "edu/archive";

    @Autowired
    private IEduArchiveService eduArchiveService;

    @Autowired
    private IEduOrgService eduOrgService;

    @RequiresPermissions("edu:archive:view")
    @GetMapping()
    public String archive(ModelMap mmap)
    {
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        return prefix + "/archive";
    }

    @RequiresPermissions("edu:archive:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(EduArchive eduArchive)
    {
        startPage();
        List<EduArchive> list = eduArchiveService.selectEduArchiveList(eduArchive);
        return getDataTable(list);
    }

    @Log(title = "资料档案", businessType = BusinessType.EXPORT)
    @RequiresPermissions("edu:archive:export")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(EduArchive eduArchive)
    {
        List<EduArchive> list = eduArchiveService.selectEduArchiveList(eduArchive);
        ExcelUtil<EduArchive> util = new ExcelUtil<EduArchive>(EduArchive.class);
        return util.exportExcel(list, "教务处资料档案数据");
    }

    @RequiresPermissions("edu:archive:remove")
    @Log(title = "资料档案", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(eduArchiveService.deleteEduArchiveByIds(ids));
    }

    @RequiresPermissions("edu:archive:add")
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        return prefix + "/add";
    }

    @RequiresPermissions("edu:archive:add")
    @Log(title = "资料档案", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated EduArchive eduArchive)
    {
        eduArchive.setCreateBy(getLoginName());
        return toAjax(eduArchiveService.insertEduArchive(eduArchive));
    }

    @RequiresPermissions("edu:archive:edit")
    @GetMapping("/edit/{archiveId}")
    public String edit(@PathVariable("archiveId") Long archiveId, ModelMap mmap)
    {
        mmap.put("archive", eduArchiveService.selectEduArchiveById(archiveId));
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        return prefix + "/edit";
    }

    @RequiresPermissions("edu:archive:view")
    @GetMapping("/detail/{archiveId}")
    public String detail(@PathVariable("archiveId") Long archiveId, ModelMap mmap)
    {
        mmap.put("archive", eduArchiveService.selectEduArchiveById(archiveId));
        mmap.put("canEdit", SecurityUtils.getSubject().isPermitted("edu:archive:edit"));
        mmap.put("canStatus", SecurityUtils.getSubject().isPermitted("edu:archive:status"));
        return prefix + "/detail";
    }

    @RequiresPermissions("edu:archive:edit")
    @Log(title = "资料档案", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated EduArchive eduArchive)
    {
        eduArchive.setUpdateBy(getLoginName());
        return toAjax(eduArchiveService.updateEduArchive(eduArchive));
    }

    @RequiresPermissions("edu:archive:status")
    @Log(title = "资料档案", businessType = BusinessType.UPDATE)
    @PostMapping("/finish/{archiveId}")
    @ResponseBody
    public AjaxResult finish(@PathVariable("archiveId") Long archiveId, @RequestParam(value = "archiveCode", required = false) String archiveCode)
    {
        return toAjax(eduArchiveService.finishEduArchive(archiveId, archiveCode));
    }

    @RequiresPermissions("edu:archive:status")
    @Log(title = "资料档案", businessType = BusinessType.UPDATE)
    @PostMapping("/supplement/{archiveId}")
    @ResponseBody
    public AjaxResult supplement(@PathVariable("archiveId") Long archiveId)
    {
        return toAjax(eduArchiveService.markSupplement(archiveId));
    }
}
