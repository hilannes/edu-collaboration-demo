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
import com.ruoyi.edu.domain.EduNoticeTask;
import com.ruoyi.edu.service.IEduNoticeTaskService;

/**
 * 教务处通知任务操作处理
 *
 * @author ruoyi
 */
@Controller
@RequestMapping("/edu/notice/task")
public class EduNoticeTaskController extends BaseController
{
    private String prefix = "edu/notice/task";

    @Autowired
    private IEduNoticeTaskService eduNoticeTaskService;

    @RequiresPermissions("edu:noticeTask:view")
    @GetMapping()
    public String task()
    {
        return prefix + "/task";
    }

    @RequiresPermissions("edu:noticeTask:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(EduNoticeTask eduNoticeTask)
    {
        startPage();
        List<EduNoticeTask> list = eduNoticeTaskService.selectEduNoticeTaskList(eduNoticeTask);
        return getDataTable(list);
    }

    @Log(title = "通知任务", businessType = BusinessType.EXPORT)
    @RequiresPermissions("edu:noticeTask:export")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(EduNoticeTask eduNoticeTask)
    {
        List<EduNoticeTask> list = eduNoticeTaskService.selectEduNoticeTaskList(eduNoticeTask);
        ExcelUtil<EduNoticeTask> util = new ExcelUtil<EduNoticeTask>(EduNoticeTask.class);
        return util.exportExcel(list, "教务处通知任务数据");
    }

    @RequiresPermissions("edu:noticeTask:remove")
    @Log(title = "通知任务", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(eduNoticeTaskService.deleteEduNoticeTaskByIds(ids));
    }

    @RequiresPermissions("edu:noticeTask:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    @RequiresPermissions("edu:noticeTask:add")
    @Log(title = "通知任务", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated EduNoticeTask eduNoticeTask)
    {
        eduNoticeTask.setCreateBy(getLoginName());
        return toAjax(eduNoticeTaskService.insertEduNoticeTask(eduNoticeTask));
    }

    @RequiresPermissions("edu:noticeTask:edit")
    @GetMapping("/edit/{noticeId}")
    public String edit(@PathVariable("noticeId") Long noticeId, ModelMap mmap)
    {
        mmap.put("notice", eduNoticeTaskService.selectEduNoticeTaskById(noticeId));
        return prefix + "/edit";
    }

    @RequiresPermissions("edu:noticeTask:edit")
    @Log(title = "通知任务", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated EduNoticeTask eduNoticeTask)
    {
        eduNoticeTask.setUpdateBy(getLoginName());
        return toAjax(eduNoticeTaskService.updateEduNoticeTask(eduNoticeTask));
    }

    @RequiresPermissions("edu:noticeTask:publish")
    @Log(title = "通知任务", businessType = BusinessType.UPDATE)
    @PostMapping("/publish/{noticeId}")
    @ResponseBody
    public AjaxResult publish(@PathVariable("noticeId") Long noticeId)
    {
        return toAjax(eduNoticeTaskService.publishEduNoticeTask(noticeId, getLoginName()));
    }

    @RequiresPermissions("edu:noticeTask:close")
    @Log(title = "通知任务", businessType = BusinessType.UPDATE)
    @PostMapping("/close/{noticeId}")
    @ResponseBody
    public AjaxResult close(@PathVariable("noticeId") Long noticeId)
    {
        return toAjax(eduNoticeTaskService.closeEduNoticeTask(noticeId));
    }
}
