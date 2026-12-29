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
import com.ruoyi.edu.domain.EduNoticeReceipt;
import com.ruoyi.edu.domain.EduNoticeTask;
import com.ruoyi.edu.domain.EduOrg;
import com.ruoyi.edu.service.IEduNoticeReceiptService;
import com.ruoyi.edu.service.IEduNoticeTaskService;
import com.ruoyi.edu.service.IEduOrgService;

/**
 * 教务处通知回执操作处理
 *
 * @author ruoyi
 */
@Controller
@RequestMapping("/edu/notice/receipt")
public class EduNoticeReceiptController extends BaseController
{
    private String prefix = "edu/notice/receipt";

    @Autowired
    private IEduNoticeReceiptService eduNoticeReceiptService;

    @Autowired
    private IEduNoticeTaskService eduNoticeTaskService;

    @Autowired
    private IEduOrgService eduOrgService;

    @RequiresPermissions("edu:noticeReceipt:view")
    @GetMapping()
    public String receipt(ModelMap mmap)
    {
        mmap.put("notices", eduNoticeTaskService.selectEduNoticeTaskList(new EduNoticeTask()));
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        return prefix + "/receipt";
    }

    @RequiresPermissions("edu:noticeReceipt:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(EduNoticeReceipt eduNoticeReceipt)
    {
        startPage();
        List<EduNoticeReceipt> list = eduNoticeReceiptService.selectEduNoticeReceiptList(eduNoticeReceipt);
        return getDataTable(list);
    }

    @Log(title = "通知回执", businessType = BusinessType.EXPORT)
    @RequiresPermissions("edu:noticeReceipt:export")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(EduNoticeReceipt eduNoticeReceipt)
    {
        List<EduNoticeReceipt> list = eduNoticeReceiptService.selectEduNoticeReceiptList(eduNoticeReceipt);
        ExcelUtil<EduNoticeReceipt> util = new ExcelUtil<EduNoticeReceipt>(EduNoticeReceipt.class);
        return util.exportExcel(list, "教务处通知回执数据");
    }

    @RequiresPermissions("edu:noticeReceipt:remove")
    @Log(title = "通知回执", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(eduNoticeReceiptService.deleteEduNoticeReceiptByIds(ids));
    }

    @RequiresPermissions("edu:noticeReceipt:add")
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        mmap.put("notices", eduNoticeTaskService.selectEduNoticeTaskList(new EduNoticeTask()));
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        return prefix + "/add";
    }

    @RequiresPermissions("edu:noticeReceipt:add")
    @Log(title = "通知回执", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated EduNoticeReceipt eduNoticeReceipt)
    {
        eduNoticeReceipt.setCreateBy(getLoginName());
        return toAjax(eduNoticeReceiptService.insertEduNoticeReceipt(eduNoticeReceipt));
    }

    @RequiresPermissions("edu:noticeReceipt:edit")
    @GetMapping("/edit/{receiptId}")
    public String edit(@PathVariable("receiptId") Long receiptId, ModelMap mmap)
    {
        mmap.put("receipt", eduNoticeReceiptService.selectEduNoticeReceiptById(receiptId));
        mmap.put("notices", eduNoticeTaskService.selectEduNoticeTaskList(new EduNoticeTask()));
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        return prefix + "/edit";
    }

    @RequiresPermissions("edu:noticeReceipt:view")
    @GetMapping("/detail/{receiptId}")
    public String detail(@PathVariable("receiptId") Long receiptId, ModelMap mmap)
    {
        mmap.put("receipt", eduNoticeReceiptService.selectEduNoticeReceiptById(receiptId));
        mmap.put("canEdit", SecurityUtils.getSubject().isPermitted("edu:noticeReceipt:edit"));
        mmap.put("canStatus", SecurityUtils.getSubject().isPermitted("edu:noticeReceipt:status"));
        return prefix + "/detail";
    }

    @RequiresPermissions("edu:noticeReceipt:edit")
    @Log(title = "通知回执", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated EduNoticeReceipt eduNoticeReceipt)
    {
        eduNoticeReceipt.setUpdateBy(getLoginName());
        return toAjax(eduNoticeReceiptService.updateEduNoticeReceipt(eduNoticeReceipt));
    }

    @RequiresPermissions("edu:noticeReceipt:status")
    @Log(title = "通知回执", businessType = BusinessType.UPDATE)
    @PostMapping("/read/{receiptId}")
    @ResponseBody
    public AjaxResult read(@PathVariable("receiptId") Long receiptId)
    {
        return toAjax(eduNoticeReceiptService.markRead(receiptId));
    }

    @RequiresPermissions("edu:noticeReceipt:status")
    @Log(title = "通知回执", businessType = BusinessType.UPDATE)
    @PostMapping("/submit/{receiptId}")
    @ResponseBody
    public AjaxResult submit(@PathVariable("receiptId") Long receiptId, @RequestParam("receiptContent") String receiptContent)
    {
        return toAjax(eduNoticeReceiptService.submitReceipt(receiptId, receiptContent));
    }

    @RequiresPermissions("edu:noticeReceipt:status")
    @Log(title = "通知回执", businessType = BusinessType.UPDATE)
    @PostMapping("/urge/{receiptId}")
    @ResponseBody
    public AjaxResult urge(@PathVariable("receiptId") Long receiptId)
    {
        return toAjax(eduNoticeReceiptService.urgeReceipt(receiptId));
    }

    @RequiresPermissions("edu:noticeReceipt:status")
    @Log(title = "通知回执", businessType = BusinessType.UPDATE)
    @PostMapping("/overdue/{receiptId}")
    @ResponseBody
    public AjaxResult overdue(@PathVariable("receiptId") Long receiptId)
    {
        return toAjax(eduNoticeReceiptService.markOverdue(receiptId));
    }
}
