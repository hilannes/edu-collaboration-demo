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
import com.ruoyi.edu.domain.EduBusinessLog;
import com.ruoyi.edu.domain.EduSealApply;
import com.ruoyi.edu.service.IEduBusinessLogService;
import com.ruoyi.edu.service.IEduOrgService;
import com.ruoyi.edu.service.IEduSealApplyService;

/**
 * 教务处用印申请操作处理
 *
 * @author ruoyi
 */
@Controller
@RequestMapping("/edu/seal")
public class EduSealApplyController extends BaseController
{
    private String prefix = "edu/seal";

    @Autowired
    private IEduSealApplyService eduSealApplyService;

    @Autowired
    private IEduOrgService eduOrgService;

    @Autowired
    private IEduBusinessLogService eduBusinessLogService;

    @RequiresPermissions("edu:seal:view")
    @GetMapping()
    public String seal(ModelMap mmap)
    {
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        return prefix + "/seal";
    }

    @RequiresPermissions("edu:seal:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(EduSealApply eduSealApply)
    {
        startPage();
        List<EduSealApply> list = eduSealApplyService.selectEduSealApplyList(eduSealApply);
        return getDataTable(list);
    }

    @Log(title = "用印申请", businessType = BusinessType.EXPORT)
    @RequiresPermissions("edu:seal:export")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(EduSealApply eduSealApply)
    {
        List<EduSealApply> list = eduSealApplyService.selectEduSealApplyList(eduSealApply);
        ExcelUtil<EduSealApply> util = new ExcelUtil<EduSealApply>(EduSealApply.class);
        return util.exportExcel(list, "用印申请数据");
    }

    @RequiresPermissions("edu:seal:remove")
    @Log(title = "用印申请", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(eduSealApplyService.deleteEduSealApplyByIds(ids));
    }

    @RequiresPermissions("edu:seal:add")
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        return prefix + "/add";
    }

    @RequiresPermissions("edu:seal:add")
    @Log(title = "用印申请", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated EduSealApply eduSealApply)
    {
        eduSealApply.setCreateBy(getLoginName());
        int rows = eduSealApplyService.insertEduSealApply(eduSealApply);
        if (rows > 0)
        {
            eduBusinessLogService.record("SEAL_APPLY", eduSealApply.getApplyId(), "用印申请提交", getLoginName(), "提交用印申请，等待审核介绍信。");
        }
        return toAjax(rows);
    }

    @RequiresPermissions("edu:seal:edit")
    @GetMapping("/edit/{applyId}")
    public String edit(@PathVariable("applyId") Long applyId, ModelMap mmap)
    {
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        mmap.put("seal", eduSealApplyService.selectEduSealApplyById(applyId));
        return prefix + "/edit";
    }

    @RequiresPermissions("edu:seal:view")
    @GetMapping("/detail/{applyId}")
    public String detail(@PathVariable("applyId") Long applyId, ModelMap mmap)
    {
        mmap.put("seal", eduSealApplyService.selectEduSealApplyById(applyId));
        mmap.put("canEdit", SecurityUtils.getSubject().isPermitted("edu:seal:edit"));
        mmap.put("canAudit", SecurityUtils.getSubject().isPermitted("edu:seal:audit"));
        mmap.put("canRegister", SecurityUtils.getSubject().isPermitted("edu:seal:register"));
        mmap.put("businessLogs", selectBusinessLogs("SEAL_APPLY", applyId));
        return prefix + "/detail";
    }

    @RequiresPermissions("edu:seal:view")
    @GetMapping("/letter/{applyId}")
    public String letter(@PathVariable("applyId") Long applyId, ModelMap mmap)
    {
        mmap.put("seal", eduSealApplyService.selectEduSealApplyById(applyId));
        return prefix + "/letter";
    }

    @RequiresPermissions("edu:seal:edit")
    @Log(title = "用印申请", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated EduSealApply eduSealApply)
    {
        eduSealApply.setUpdateBy(getLoginName());
        return toAjax(eduSealApplyService.updateEduSealApply(eduSealApply));
    }

    @RequiresPermissions("edu:seal:audit")
    @Log(title = "用印申请", businessType = BusinessType.UPDATE)
    @PostMapping("/approve/{applyId}")
    @ResponseBody
    public AjaxResult approve(@PathVariable("applyId") Long applyId)
    {
        int rows = eduSealApplyService.approveEduSealApply(applyId, getLoginName());
        if (rows > 0)
        {
            eduBusinessLogService.record("SEAL_APPLY", applyId, "介绍信审核", getLoginName(), "审核通过并生成正式介绍信。");
            eduBusinessLogService.record("SEAL_APPLY", applyId, "介绍信生成", getLoginName(), "系统生成介绍信编号、正文、生成时间和有效期。");
        }
        return toAjax(rows);
    }

    @RequiresPermissions("edu:seal:audit")
    @Log(title = "用印申请", businessType = BusinessType.UPDATE)
    @PostMapping("/return/{applyId}")
    @ResponseBody
    public AjaxResult returnBack(@PathVariable("applyId") Long applyId, @RequestParam("returnReason") String returnReason)
    {
        int rows = eduSealApplyService.returnEduSealApply(applyId, getLoginName(), returnReason);
        if (rows > 0)
        {
            eduBusinessLogService.record("SEAL_APPLY", applyId, "退回修改", getLoginName(), returnReason);
        }
        return toAjax(rows);
    }

    @RequiresPermissions("edu:seal:register")
    @Log(title = "用印申请", businessType = BusinessType.UPDATE)
    @PostMapping("/seal/{applyId}")
    @ResponseBody
    public AjaxResult sealRegister(@PathVariable("applyId") Long applyId)
    {
        int rows = eduSealApplyService.sealEduSealApply(applyId, getLoginName());
        if (rows > 0)
        {
            eduBusinessLogService.record("SEAL_APPLY", applyId, "登记领取", getLoginName(), "申请人已线下领取/办理。");
        }
        return toAjax(rows);
    }

    private List<EduBusinessLog> selectBusinessLogs(String businessType, Long businessId)
    {
        EduBusinessLog log = new EduBusinessLog();
        log.setBusinessType(businessType);
        log.setBusinessId(businessId);
        return eduBusinessLogService.selectEduBusinessLogList(log);
    }
}
