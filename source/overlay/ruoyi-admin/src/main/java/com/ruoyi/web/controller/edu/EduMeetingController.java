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
import org.springframework.web.bind.annotation.ResponseBody;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.edu.domain.EduMeeting;
import com.ruoyi.edu.service.IEduMeetingService;

/**
 * 教务处会议活动操作处理
 *
 * @author ruoyi
 */
@Controller
@RequestMapping("/edu/meeting")
public class EduMeetingController extends BaseController
{
    private String prefix = "edu/meeting";

    @Autowired
    private IEduMeetingService eduMeetingService;

    @RequiresPermissions("edu:meeting:view")
    @GetMapping()
    public String meeting()
    {
        return prefix + "/meeting";
    }

    @RequiresPermissions("edu:meeting:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(EduMeeting eduMeeting)
    {
        startPage();
        List<EduMeeting> list = eduMeetingService.selectEduMeetingList(eduMeeting);
        return getDataTable(list);
    }

    @Log(title = "会议活动", businessType = BusinessType.EXPORT)
    @RequiresPermissions("edu:meeting:export")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(EduMeeting eduMeeting)
    {
        List<EduMeeting> list = eduMeetingService.selectEduMeetingList(eduMeeting);
        ExcelUtil<EduMeeting> util = new ExcelUtil<EduMeeting>(EduMeeting.class);
        return util.exportExcel(list, "会议活动数据");
    }

    @RequiresPermissions("edu:meeting:remove")
    @Log(title = "会议活动", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(eduMeetingService.deleteEduMeetingByIds(ids));
    }

    @RequiresPermissions("edu:meeting:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    @RequiresPermissions("edu:meeting:add")
    @Log(title = "会议活动", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated EduMeeting eduMeeting)
    {
        eduMeeting.setCreateBy(getLoginName());
        return toAjax(eduMeetingService.insertEduMeeting(eduMeeting));
    }

    @RequiresPermissions("edu:meeting:edit")
    @GetMapping("/edit/{meetingId}")
    public String edit(@PathVariable("meetingId") Long meetingId, ModelMap mmap)
    {
        mmap.put("meeting", eduMeetingService.selectEduMeetingById(meetingId));
        return prefix + "/edit";
    }

    @RequiresPermissions("edu:meeting:view")
    @GetMapping("/detail/{meetingId}")
    public String detail(@PathVariable("meetingId") Long meetingId, ModelMap mmap)
    {
        mmap.put("meeting", eduMeetingService.selectEduMeetingById(meetingId));
        mmap.put("canEdit", SecurityUtils.getSubject().isPermitted("edu:meeting:edit"));
        mmap.put("canStatus", SecurityUtils.getSubject().isPermitted("edu:meeting:status"));
        return prefix + "/detail";
    }

    @RequiresPermissions("edu:meeting:edit")
    @Log(title = "会议活动", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated EduMeeting eduMeeting)
    {
        eduMeeting.setUpdateBy(getLoginName());
        return toAjax(eduMeetingService.updateEduMeeting(eduMeeting));
    }

    @RequiresPermissions("edu:meeting:status")
    @Log(title = "会议活动", businessType = BusinessType.UPDATE)
    @PostMapping("/publish/{meetingId}")
    @ResponseBody
    public AjaxResult publish(@PathVariable("meetingId") Long meetingId)
    {
        return toAjax(eduMeetingService.publishEduMeeting(meetingId));
    }

    @RequiresPermissions("edu:meeting:status")
    @Log(title = "会议活动", businessType = BusinessType.UPDATE)
    @PostMapping("/finish/{meetingId}")
    @ResponseBody
    public AjaxResult finish(@PathVariable("meetingId") Long meetingId)
    {
        return toAjax(eduMeetingService.finishEduMeeting(meetingId));
    }

    @RequiresPermissions("edu:meeting:status")
    @Log(title = "会议活动", businessType = BusinessType.UPDATE)
    @PostMapping("/cancel/{meetingId}")
    @ResponseBody
    public AjaxResult cancel(@PathVariable("meetingId") Long meetingId)
    {
        return toAjax(eduMeetingService.cancelEduMeeting(meetingId));
    }
}
