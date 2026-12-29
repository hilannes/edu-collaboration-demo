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
import com.ruoyi.edu.domain.EduMaterialBatch;
import com.ruoyi.edu.domain.EduProject;
import com.ruoyi.edu.service.IEduBusinessLogService;
import com.ruoyi.edu.service.IEduMaterialBatchService;
import com.ruoyi.edu.service.IEduOrgService;
import com.ruoyi.edu.service.IEduProjectService;

/**
 * 教研项目操作处理
 *
 * @author ruoyi
 */
@Controller
@RequestMapping("/edu/project")
public class EduProjectController extends BaseController
{
    private String prefix = "edu/project";

    @Autowired
    private IEduProjectService eduProjectService;

    @Autowired
    private IEduOrgService eduOrgService;

    @Autowired
    private IEduMaterialBatchService eduMaterialBatchService;

    @Autowired
    private IEduBusinessLogService eduBusinessLogService;

    @RequiresPermissions("edu:project:view")
    @GetMapping()
    public String project(ModelMap mmap)
    {
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        return prefix + "/project";
    }

    @RequiresPermissions("edu:project:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(EduProject eduProject)
    {
        startPage();
        List<EduProject> list = eduProjectService.selectEduProjectList(eduProject);
        return getDataTable(list);
    }

    @Log(title = "项目管理", businessType = BusinessType.EXPORT)
    @RequiresPermissions("edu:project:export")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(EduProject eduProject)
    {
        List<EduProject> list = eduProjectService.selectEduProjectList(eduProject);
        ExcelUtil<EduProject> util = new ExcelUtil<EduProject>(EduProject.class);
        return util.exportExcel(list, "教研项目数据");
    }

    @RequiresPermissions("edu:project:remove")
    @Log(title = "项目管理", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(eduProjectService.deleteEduProjectByIds(ids));
    }

    @RequiresPermissions("edu:project:add")
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        mmap.put("batches", eduMaterialBatchService.selectEduMaterialBatchList(new EduMaterialBatch()));
        return prefix + "/add";
    }

    @RequiresPermissions("edu:project:add")
    @Log(title = "项目管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated EduProject eduProject)
    {
        eduProject.setCreateBy(getLoginName());
        int rows = eduProjectService.insertEduProject(eduProject);
        if (rows > 0)
        {
            eduBusinessLogService.record("PROJECT", eduProject.getProjectId(), "项目创建", getLoginName(), "建立项目生命周期台账。");
        }
        return toAjax(rows);
    }

    @RequiresPermissions("edu:project:edit")
    @GetMapping("/edit/{projectId}")
    public String edit(@PathVariable("projectId") Long projectId, ModelMap mmap)
    {
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        mmap.put("batches", eduMaterialBatchService.selectEduMaterialBatchList(new EduMaterialBatch()));
        mmap.put("project", eduProjectService.selectEduProjectById(projectId));
        return prefix + "/edit";
    }

    @RequiresPermissions("edu:project:view")
    @GetMapping("/detail/{projectId}")
    public String detail(@PathVariable("projectId") Long projectId, ModelMap mmap)
    {
        mmap.put("project", eduProjectService.selectEduProjectById(projectId));
        mmap.put("canEdit", SecurityUtils.getSubject().isPermitted("edu:project:edit"));
        mmap.put("canStatus", SecurityUtils.getSubject().isPermitted("edu:project:status"));
        mmap.put("canArchive", SecurityUtils.getSubject().isPermitted("edu:project:archive"));
        mmap.put("businessLogs", selectBusinessLogs("PROJECT", projectId));
        return prefix + "/detail";
    }

    @RequiresPermissions("edu:project:edit")
    @Log(title = "项目管理", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated EduProject eduProject)
    {
        eduProject.setUpdateBy(getLoginName());
        return toAjax(eduProjectService.updateEduProject(eduProject));
    }

    @RequiresPermissions("edu:project:status")
    @Log(title = "项目管理", businessType = BusinessType.UPDATE)
    @PostMapping("/status/{projectId}")
    @ResponseBody
    public AjaxResult changeStatus(@PathVariable("projectId") Long projectId, @RequestParam("status") String status)
    {
        int rows = eduProjectService.changeEduProjectStatus(projectId, status);
        if (rows > 0)
        {
            eduBusinessLogService.record("PROJECT", projectId, "项目状态变更", getLoginName(), "项目状态调整为：" + projectStatusName(status));
        }
        return toAjax(rows);
    }

    @RequiresPermissions("edu:project:archive")
    @Log(title = "项目管理", businessType = BusinessType.UPDATE)
    @PostMapping("/archive/{projectId}")
    @ResponseBody
    public AjaxResult archive(@PathVariable("projectId") Long projectId, @RequestParam("archiveCode") String archiveCode)
    {
        int rows = eduProjectService.archiveEduProject(projectId, archiveCode);
        if (rows > 0)
        {
            eduBusinessLogService.record("PROJECT", projectId, "结项归档", getLoginName(), "项目已结项归档，档案编号：" + archiveCode);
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

    private String projectStatusName(String status)
    {
        if ("1".equals(status))
        {
            return "已立项";
        }
        if ("2".equals(status))
        {
            return "在研";
        }
        if ("3".equals(status))
        {
            return "中期检查";
        }
        if ("4".equals(status))
        {
            return "已结项";
        }
        if ("5".equals(status))
        {
            return "终止";
        }
        return "储备";
    }
}
