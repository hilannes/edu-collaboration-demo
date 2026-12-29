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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.edu.domain.EduOperationIssue;
import com.ruoyi.edu.service.IEduOperationIssueService;
import com.ruoyi.edu.service.IEduOrgService;

/**
 * 教学运行简化工单操作处理
 *
 * @author ruoyi
 */
@Controller
@RequestMapping("/edu/operation")
public class EduOperationIssueController extends BaseController
{
    private String prefix = "edu/operation";

    @Autowired
    private IEduOperationIssueService eduOperationIssueService;

    @Autowired
    private IEduOrgService eduOrgService;

    @RequiresPermissions("edu:operation:view")
    @GetMapping()
    public String operation(ModelMap mmap)
    {
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        return prefix + "/operation";
    }

    @RequiresPermissions("edu:operation:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(EduOperationIssue eduOperationIssue)
    {
        startPage();
        List<EduOperationIssue> list = eduOperationIssueService.selectEduOperationIssueList(eduOperationIssue);
        return getDataTable(list);
    }

    @Log(title = "教学运行工单", businessType = BusinessType.EXPORT)
    @RequiresPermissions("edu:operation:export")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(EduOperationIssue eduOperationIssue)
    {
        List<EduOperationIssue> list = eduOperationIssueService.selectEduOperationIssueList(eduOperationIssue);
        ExcelUtil<EduOperationIssue> util = new ExcelUtil<EduOperationIssue>(EduOperationIssue.class);
        return util.exportExcel(list, "教学运行简化工单数据");
    }

    @RequiresPermissions("edu:operation:remove")
    @Log(title = "教学运行工单", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(eduOperationIssueService.deleteEduOperationIssueByIds(ids));
    }

    @RequiresPermissions("edu:operation:add")
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        return prefix + "/add";
    }

    @RequiresPermissions("edu:operation:add")
    @Log(title = "教学运行工单", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated EduOperationIssue eduOperationIssue)
    {
        eduOperationIssue.setCreateBy(getLoginName());
        return toAjax(eduOperationIssueService.insertEduOperationIssue(eduOperationIssue));
    }

    @RequiresPermissions("edu:operation:edit")
    @GetMapping("/edit/{issueId}")
    public String edit(@PathVariable("issueId") Long issueId, ModelMap mmap)
    {
        mmap.put("issue", eduOperationIssueService.selectEduOperationIssueById(issueId));
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        return prefix + "/edit";
    }

    @RequiresPermissions("edu:operation:edit")
    @Log(title = "教学运行工单", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated EduOperationIssue eduOperationIssue)
    {
        eduOperationIssue.setUpdateBy(getLoginName());
        return toAjax(eduOperationIssueService.updateEduOperationIssue(eduOperationIssue));
    }

    @RequiresPermissions("edu:operation:status")
    @Log(title = "教学运行工单", businessType = BusinessType.UPDATE)
    @PostMapping("/status/{issueId}")
    @ResponseBody
    public AjaxResult status(@PathVariable("issueId") Long issueId, @RequestParam("status") String status)
    {
        return toAjax(eduOperationIssueService.changeStatus(issueId, status));
    }

    @RequiresPermissions("edu:operation:status")
    @Log(title = "教学运行工单", businessType = BusinessType.UPDATE)
    @PostMapping("/close/{issueId}")
    @ResponseBody
    public AjaxResult close(@PathVariable("issueId") Long issueId, @RequestParam("handleResult") String handleResult)
    {
        return toAjax(eduOperationIssueService.closeIssue(issueId, handleResult));
    }
}
