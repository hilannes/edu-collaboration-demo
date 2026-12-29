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
import com.ruoyi.edu.domain.EduMaterialBatch;
import com.ruoyi.edu.service.IEduMaterialBatchService;

/**
 * 材料申报批次操作处理
 *
 * @author ruoyi
 */
@Controller
@RequestMapping("/edu/material/batch")
public class EduMaterialBatchController extends BaseController
{
    private String prefix = "edu/material/batch";

    @Autowired
    private IEduMaterialBatchService eduMaterialBatchService;

    @RequiresPermissions("edu:materialBatch:view")
    @GetMapping()
    public String batch()
    {
        return prefix + "/batch";
    }

    @RequiresPermissions("edu:materialBatch:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(EduMaterialBatch eduMaterialBatch)
    {
        startPage();
        List<EduMaterialBatch> list = eduMaterialBatchService.selectEduMaterialBatchList(eduMaterialBatch);
        return getDataTable(list);
    }

    @Log(title = "申报入口", businessType = BusinessType.EXPORT)
    @RequiresPermissions("edu:materialBatch:export")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(EduMaterialBatch eduMaterialBatch)
    {
        List<EduMaterialBatch> list = eduMaterialBatchService.selectEduMaterialBatchList(eduMaterialBatch);
        ExcelUtil<EduMaterialBatch> util = new ExcelUtil<EduMaterialBatch>(EduMaterialBatch.class);
        return util.exportExcel(list, "材料申报批次数据");
    }

    @RequiresPermissions("edu:materialBatch:remove")
    @Log(title = "申报入口", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(eduMaterialBatchService.deleteEduMaterialBatchByIds(ids));
    }

    @RequiresPermissions("edu:materialBatch:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    @RequiresPermissions("edu:materialBatch:add")
    @Log(title = "申报入口", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated EduMaterialBatch eduMaterialBatch)
    {
        eduMaterialBatch.setCreateBy(getLoginName());
        return toAjax(eduMaterialBatchService.insertEduMaterialBatch(eduMaterialBatch));
    }

    @RequiresPermissions("edu:materialBatch:edit")
    @GetMapping("/edit/{batchId}")
    public String edit(@PathVariable("batchId") Long batchId, ModelMap mmap)
    {
        mmap.put("batch", eduMaterialBatchService.selectEduMaterialBatchById(batchId));
        return prefix + "/edit";
    }

    @RequiresPermissions("edu:materialBatch:edit")
    @Log(title = "申报入口", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated EduMaterialBatch eduMaterialBatch)
    {
        eduMaterialBatch.setUpdateBy(getLoginName());
        return toAjax(eduMaterialBatchService.updateEduMaterialBatch(eduMaterialBatch));
    }
}
