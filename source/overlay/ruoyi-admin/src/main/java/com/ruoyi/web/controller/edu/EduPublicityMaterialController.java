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
import com.ruoyi.edu.domain.EduProject;
import com.ruoyi.edu.domain.EduPublicityMaterial;
import com.ruoyi.edu.service.IEduOrgService;
import com.ruoyi.edu.service.IEduProjectService;
import com.ruoyi.edu.service.IEduPublicityMaterialService;

/**
 * 教学宣传素材操作处理
 *
 * @author ruoyi
 */
@Controller
@RequestMapping("/edu/publicity")
public class EduPublicityMaterialController extends BaseController
{
    private String prefix = "edu/publicity";

    @Autowired
    private IEduPublicityMaterialService eduPublicityMaterialService;

    @Autowired
    private IEduOrgService eduOrgService;

    @Autowired
    private IEduProjectService eduProjectService;

    @RequiresPermissions("edu:publicity:view")
    @GetMapping()
    public String publicity(ModelMap mmap)
    {
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        mmap.put("projects", eduProjectService.selectEduProjectList(new EduProject()));
        return prefix + "/publicity";
    }

    @RequiresPermissions("edu:publicity:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(EduPublicityMaterial eduPublicityMaterial)
    {
        startPage();
        List<EduPublicityMaterial> list = eduPublicityMaterialService.selectEduPublicityMaterialList(eduPublicityMaterial);
        return getDataTable(list);
    }

    @Log(title = "宣传素材", businessType = BusinessType.EXPORT)
    @RequiresPermissions("edu:publicity:export")
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(EduPublicityMaterial eduPublicityMaterial)
    {
        List<EduPublicityMaterial> list = eduPublicityMaterialService.selectEduPublicityMaterialList(eduPublicityMaterial);
        ExcelUtil<EduPublicityMaterial> util = new ExcelUtil<EduPublicityMaterial>(EduPublicityMaterial.class);
        return util.exportExcel(list, "教学宣传素材数据");
    }

    @RequiresPermissions("edu:publicity:remove")
    @Log(title = "宣传素材", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(eduPublicityMaterialService.deleteEduPublicityMaterialByIds(ids));
    }

    @RequiresPermissions("edu:publicity:add")
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        mmap.put("projects", eduProjectService.selectEduProjectList(new EduProject()));
        return prefix + "/add";
    }

    @RequiresPermissions("edu:publicity:add")
    @Log(title = "宣传素材", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated EduPublicityMaterial eduPublicityMaterial)
    {
        eduPublicityMaterial.setCreateBy(getLoginName());
        return toAjax(eduPublicityMaterialService.insertEduPublicityMaterial(eduPublicityMaterial));
    }

    @RequiresPermissions("edu:publicity:edit")
    @GetMapping("/edit/{materialId}")
    public String edit(@PathVariable("materialId") Long materialId, ModelMap mmap)
    {
        mmap.put("material", eduPublicityMaterialService.selectEduPublicityMaterialById(materialId));
        mmap.put("orgs", eduOrgService.selectEduOrgAll());
        mmap.put("projects", eduProjectService.selectEduProjectList(new EduProject()));
        return prefix + "/edit";
    }

    @RequiresPermissions("edu:publicity:edit")
    @Log(title = "宣传素材", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated EduPublicityMaterial eduPublicityMaterial)
    {
        eduPublicityMaterial.setUpdateBy(getLoginName());
        return toAjax(eduPublicityMaterialService.updateEduPublicityMaterial(eduPublicityMaterial));
    }

    @RequiresPermissions("edu:publicity:status")
    @Log(title = "宣传素材", businessType = BusinessType.UPDATE)
    @PostMapping("/status/{materialId}")
    @ResponseBody
    public AjaxResult status(@PathVariable("materialId") Long materialId, @RequestParam("status") String status)
    {
        return toAjax(eduPublicityMaterialService.changeStatus(materialId, status));
    }

    @RequiresPermissions("edu:publicity:status")
    @Log(title = "宣传素材", businessType = BusinessType.UPDATE)
    @PostMapping("/publish/{materialId}")
    @ResponseBody
    public AjaxResult publish(@PathVariable("materialId") Long materialId, @RequestParam("publishChannel") String publishChannel, @RequestParam("publishUrl") String publishUrl)
    {
        return toAjax(eduPublicityMaterialService.publishMaterial(materialId, publishChannel, publishUrl));
    }

    @RequiresPermissions("edu:publicity:status")
    @Log(title = "宣传素材", businessType = BusinessType.UPDATE)
    @PostMapping("/archive/{materialId}")
    @ResponseBody
    public AjaxResult archive(@PathVariable("materialId") Long materialId, @RequestParam("archiveCode") String archiveCode)
    {
        return toAjax(eduPublicityMaterialService.archiveMaterial(materialId, archiveCode));
    }
}
