package com.ruoyi.web.controller.edu;

import java.util.List;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.apache.shiro.SecurityUtils;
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
import com.ruoyi.edu.domain.EduMaterialBatch;
import com.ruoyi.edu.domain.EduMaterialSubmission;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.edu.domain.EduOrg;
import com.ruoyi.edu.service.IEduBusinessLogService;
import com.ruoyi.edu.service.IEduMaterialBatchService;
import com.ruoyi.edu.service.IEduMaterialFileService;
import com.ruoyi.edu.service.IEduMaterialSubmissionService;
import com.ruoyi.edu.service.IEduOrgService;

/**
 * 材料提交记录操作处理
 *
 * @author ruoyi
 */
@Controller
@RequestMapping("/edu/material/submission")
public class EduMaterialSubmissionController extends BaseController
{
    private String prefix = "edu/material/submission";

    @Autowired
    private IEduMaterialSubmissionService eduMaterialSubmissionService;

    @Autowired
    private IEduMaterialBatchService eduMaterialBatchService;

    @Autowired
    private IEduOrgService eduOrgService;

    @Autowired
    private IEduMaterialFileService eduMaterialFileService;

    @Autowired
    private IEduBusinessLogService eduBusinessLogService;

    @RequiresPermissions("edu:materialSubmission:view")
    @GetMapping()
    public String submission(ModelMap mmap)
    {
        mmap.put("batches", eduMaterialBatchService.selectEduMaterialBatchList(new EduMaterialBatch()));
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        mmap.put("eduStaff", isEduStaff() || ShiroUtils.isAdmin());
        return prefix + "/submission";
    }

    @RequiresPermissions("edu:materialSubmission:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(EduMaterialSubmission eduMaterialSubmission)
    {
        if (!isEduStaff() && !ShiroUtils.isAdmin())
        {
            Long orgId = eduMaterialFileService.selectOrgIdByLoginName(getLoginName());
            eduMaterialSubmission.setOrgId(orgId == null ? -1L : orgId);
        }
        startPage();
        List<EduMaterialSubmission> list = eduMaterialSubmissionService.selectEduMaterialSubmissionList(eduMaterialSubmission);
        return getDataTable(list);
    }

    @Log(title = "提交记录", businessType = BusinessType.EXPORT)
    @RequiresPermissions("edu:materialSubmission:export")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(EduMaterialSubmission eduMaterialSubmission)
    {
        List<EduMaterialSubmission> list = eduMaterialSubmissionService.selectEduMaterialSubmissionList(eduMaterialSubmission);
        ExcelUtil<EduMaterialSubmission> util = new ExcelUtil<EduMaterialSubmission>(EduMaterialSubmission.class);
        return util.exportExcel(list, "材料提交记录数据");
    }

    @RequiresPermissions("edu:materialSubmission:remove")
    @Log(title = "提交记录", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        if (!isEduStaff() && !ShiroUtils.isAdmin())
        {
            return error("学院账号不能删除提交记录，如需撤回请联系教务处业务人员处理。");
        }
        return toAjax(eduMaterialSubmissionService.deleteEduMaterialSubmissionByIds(ids));
    }

    @RequiresPermissions("edu:materialSubmission:add")
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        Long orgId = eduMaterialFileService.selectOrgIdByLoginName(getLoginName());
        boolean eduStaff = isEduStaff() || ShiroUtils.isAdmin();
        mmap.put("batches", eduMaterialBatchService.selectEduMaterialBatchActiveList());
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        mmap.put("eduStaff", eduStaff);
        mmap.put("currentOrgId", orgId);
        mmap.put("currentOrg", orgId == null ? null : eduOrgService.selectEduOrgById(orgId));
        mmap.put("currentUserName", getSysUser().getUserName());
        return prefix + "/add";
    }

    @RequiresPermissions("edu:materialSubmission:add")
    @Log(title = "提交记录", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated EduMaterialSubmission eduMaterialSubmission)
    {
        if (!isEduStaff() && !ShiroUtils.isAdmin())
        {
            Long orgId = eduMaterialFileService.selectOrgIdByLoginName(getLoginName());
            if (orgId == null)
            {
                return error("当前账号未绑定学院，请联系教务处管理员维护机构联系人。");
            }
            eduMaterialSubmission.setOrgId(orgId);
            if (StringUtils.isEmpty(eduMaterialSubmission.getSubmitter()))
            {
                eduMaterialSubmission.setSubmitter(getSysUser().getUserName());
            }
        }
        eduMaterialSubmission.setCreateBy(getLoginName());
        int rows = eduMaterialSubmissionService.insertEduMaterialSubmission(eduMaterialSubmission);
        if (rows > 0)
        {
            eduBusinessLogService.record("MATERIAL_SUBMISSION", eduMaterialSubmission.getSubmissionId(), "材料提交", getLoginName(), "新增材料提交记录，等待上传文件或审核。");
        }
        return toAjax(rows);
    }

    @RequiresPermissions("edu:materialSubmission:edit")
    @GetMapping("/edit/{submissionId}")
    public String edit(@PathVariable("submissionId") Long submissionId, ModelMap mmap)
    {
        if (!eduMaterialFileService.canManageSubmission(submissionId, getLoginName(), isEduStaff() || ShiroUtils.isAdmin()))
        {
            return "error/unauth";
        }
        boolean eduStaff = isEduStaff() || ShiroUtils.isAdmin();
        EduMaterialSubmission submission = eduMaterialSubmissionService.selectEduMaterialSubmissionById(submissionId);
        mmap.put("batches", eduMaterialBatchService.selectEduMaterialBatchList(new EduMaterialBatch()));
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        mmap.put("eduStaff", eduStaff);
        mmap.put("currentOrg", submission == null ? null : eduOrgService.selectEduOrgById(submission.getOrgId()));
        mmap.put("submission", submission);
        return prefix + "/edit";
    }

    @RequiresPermissions("edu:materialSubmission:view")
    @GetMapping("/detail/{submissionId}")
    public String detail(@PathVariable("submissionId") Long submissionId, ModelMap mmap)
    {
        if (!eduMaterialFileService.canManageSubmission(submissionId, getLoginName(), isEduStaff() || ShiroUtils.isAdmin()))
        {
            return "error/unauth";
        }
        EduMaterialSubmission submission = eduMaterialSubmissionService.selectEduMaterialSubmissionById(submissionId);
        mmap.put("submission", submission);
        mmap.put("canEdit", SecurityUtils.getSubject().isPermitted("edu:materialSubmission:edit"));
        mmap.put("canFile", SecurityUtils.getSubject().isPermitted("edu:materialFile:view"));
        mmap.put("canPrecheck", SecurityUtils.getSubject().isPermitted("edu:materialSubmission:precheck"));
        mmap.put("canAudit", SecurityUtils.getSubject().isPermitted("edu:materialSubmission:audit"));
        mmap.put("canArchive", SecurityUtils.getSubject().isPermitted("edu:materialSubmission:archive"));
        mmap.put("businessLogs", selectBusinessLogs("MATERIAL_SUBMISSION", submissionId));
        return prefix + "/detail";
    }

    @RequiresPermissions("edu:materialSubmission:edit")
    @Log(title = "提交记录", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated EduMaterialSubmission eduMaterialSubmission)
    {
        if (!eduMaterialFileService.canManageSubmission(eduMaterialSubmission.getSubmissionId(), getLoginName(), isEduStaff() || ShiroUtils.isAdmin()))
        {
            return error("无权修改该提交记录");
        }
        if (!isEduStaff() && !ShiroUtils.isAdmin())
        {
            EduMaterialSubmission oldSubmission = eduMaterialSubmissionService.selectEduMaterialSubmissionById(eduMaterialSubmission.getSubmissionId());
            if (oldSubmission == null)
            {
                return error("提交记录不存在");
            }
            if ("3".equals(oldSubmission.getAuditStatus()) || "4".equals(oldSubmission.getAuditStatus()))
            {
                return error("材料已审核通过或归档，不能继续修改");
            }
            eduMaterialSubmission.setOrgId(oldSubmission.getOrgId());
            eduMaterialSubmission.setPrecheckStatus(oldSubmission.getPrecheckStatus());
            eduMaterialSubmission.setPrecheckResult(oldSubmission.getPrecheckResult());
            eduMaterialSubmission.setAuditStatus(oldSubmission.getAuditStatus());
            eduMaterialSubmission.setReturnReason(oldSubmission.getReturnReason());
            eduMaterialSubmission.setArchiveCode(oldSubmission.getArchiveCode());
        }
        eduMaterialSubmission.setUpdateBy(getLoginName());
        return toAjax(eduMaterialSubmissionService.updateEduMaterialSubmission(eduMaterialSubmission));
    }

    @RequiresPermissions("edu:materialSubmission:precheck")
    @Log(title = "提交记录", businessType = BusinessType.UPDATE)
    @PostMapping("/precheck/{submissionId}")
    @ResponseBody
    public AjaxResult precheck(@PathVariable("submissionId") Long submissionId)
    {
        int rows = eduMaterialSubmissionService.precheckEduMaterialSubmission(submissionId);
        if (rows > 0)
        {
            eduBusinessLogService.record("MATERIAL_SUBMISSION", submissionId, "预审", getLoginName(), "材料基础信息和文件数量预审通过。");
        }
        return toAjax(rows);
    }

    @RequiresPermissions("edu:materialSubmission:audit")
    @Log(title = "提交记录", businessType = BusinessType.UPDATE)
    @PostMapping("/approve/{submissionId}")
    @ResponseBody
    public AjaxResult approve(@PathVariable("submissionId") Long submissionId)
    {
        int rows = eduMaterialSubmissionService.approveEduMaterialSubmission(submissionId);
        if (rows > 0)
        {
            eduBusinessLogService.record("MATERIAL_SUBMISSION", submissionId, "审核通过", getLoginName(), "材料提交记录已通过人工审核。");
        }
        return toAjax(rows);
    }

    @RequiresPermissions("edu:materialSubmission:audit")
    @Log(title = "提交记录", businessType = BusinessType.UPDATE)
    @PostMapping("/return/{submissionId}")
    @ResponseBody
    public AjaxResult returnBack(@PathVariable("submissionId") Long submissionId, @RequestParam("returnReason") String returnReason)
    {
        int rows = eduMaterialSubmissionService.returnEduMaterialSubmission(submissionId, returnReason);
        if (rows > 0)
        {
            eduBusinessLogService.record("MATERIAL_SUBMISSION", submissionId, "退回修改", getLoginName(), returnReason);
        }
        return toAjax(rows);
    }

    @RequiresPermissions("edu:materialSubmission:archive")
    @Log(title = "提交记录", businessType = BusinessType.UPDATE)
    @PostMapping("/archive/{submissionId}")
    @ResponseBody
    public AjaxResult archive(@PathVariable("submissionId") Long submissionId, @RequestParam("archiveCode") String archiveCode)
    {
        int rows = eduMaterialSubmissionService.archiveEduMaterialSubmission(submissionId, archiveCode);
        if (rows > 0)
        {
            eduBusinessLogService.record("MATERIAL_SUBMISSION", submissionId, "归档", getLoginName(), "材料已归档，归档编号：" + archiveCode);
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

    private boolean isEduStaff()
    {
        return SecurityUtils.getSubject().isPermitted("edu:materialSubmission:audit")
                || SecurityUtils.getSubject().isPermitted("edu:materialSubmission:archive");
    }
}
