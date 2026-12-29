package com.ruoyi.web.controller.edu;

import java.util.List;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.edu.domain.EduMaterialFile;
import com.ruoyi.edu.domain.EduMaterialSubmission;
import com.ruoyi.edu.service.IEduBusinessLogService;
import com.ruoyi.edu.service.IEduMaterialFileService;
import com.ruoyi.edu.service.IEduMaterialSubmissionService;

/**
 * 材料申报附件操作处理
 *
 * @author ruoyi
 */
@Controller
@RequestMapping("/edu/material/file")
public class EduMaterialFileController extends BaseController
{
    private String prefix = "edu/material/file";

    @Autowired
    private IEduMaterialFileService eduMaterialFileService;

    @Autowired
    private IEduMaterialSubmissionService eduMaterialSubmissionService;

    @Autowired
    private IEduBusinessLogService eduBusinessLogService;

    @RequiresPermissions("edu:materialFile:view")
    @GetMapping("/{submissionId}")
    public String file(@PathVariable("submissionId") Long submissionId, ModelMap mmap)
    {
        try
        {
            EduMaterialSubmission submission = eduMaterialSubmissionService.selectEduMaterialSubmissionById(submissionId);
            if (submission == null)
            {
                mmap.put("loadError", "没有找到对应的材料提交记录，请刷新提交记录列表后重试。");
                return prefix + "/files";
            }
            boolean staff = isEduStaff() || ShiroUtils.isAdmin();
            if (!eduMaterialFileService.canManageSubmission(submissionId, getLoginName(), staff))
            {
                return "error/unauth";
            }
            mmap.put("submission", submission);
            mmap.put("locked", "3".equals(submission.getAuditStatus()) || "4".equals(submission.getAuditStatus()));
            mmap.put("canEdit", !isEduStaff() || staff);
            return prefix + "/files";
        }
        catch (Exception e)
        {
            mmap.put("loadError", "材料文件加载失败：" + e.getMessage());
            return prefix + "/files";
        }
    }

    @RequiresPermissions("edu:materialFile:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(EduMaterialFile eduMaterialFile)
    {
        boolean staff = isEduStaff() || ShiroUtils.isAdmin();
        if (!eduMaterialFileService.canManageSubmission(eduMaterialFile.getSubmissionId(), getLoginName(), staff))
        {
            return getDataTable(java.util.Collections.emptyList());
        }
        startPage();
        List<EduMaterialFile> list = eduMaterialFileService.selectEduMaterialFileList(eduMaterialFile);
        return getDataTable(list);
    }

    @RequiresPermissions("edu:materialFile:upload")
    @Log(title = "材料附件", businessType = BusinessType.INSERT)
    @PostMapping("/upload/{submissionId}")
    @ResponseBody
    public AjaxResult upload(@PathVariable("submissionId") Long submissionId, @RequestParam("files") MultipartFile[] files)
    {
        try
        {
            boolean staff = isEduStaff() || ShiroUtils.isAdmin();
            if (!eduMaterialFileService.canManageSubmission(submissionId, getLoginName(), staff))
            {
                return error("无权操作该学院材料。");
            }
            int rows = eduMaterialFileService.uploadMaterialFiles(submissionId, files, getLoginName());
            if (rows > 0)
            {
                eduBusinessLogService.record("MATERIAL_SUBMISSION", submissionId, "文件上传", getLoginName(), "上传材料文件 " + rows + " 个。");
            }
            return toAjax(rows);
        }
        catch (Exception e)
        {
            return error(e.getMessage());
        }
    }

    @RequiresPermissions("edu:materialFile:replace")
    @Log(title = "材料附件", businessType = BusinessType.UPDATE)
    @PostMapping("/replace/{fileId}")
    @ResponseBody
    public AjaxResult replace(@PathVariable("fileId") Long fileId, @RequestParam("file") MultipartFile file)
    {
        try
        {
            boolean staff = isEduStaff() || ShiroUtils.isAdmin();
            if (!eduMaterialFileService.canManageFile(fileId, getLoginName(), staff))
            {
                return error("无权操作该材料文件。");
            }
            EduMaterialFile materialFile = eduMaterialFileService.selectEduMaterialFileById(fileId);
            int rows = eduMaterialFileService.replaceMaterialFile(fileId, file, getLoginName());
            if (rows > 0 && materialFile != null)
            {
                eduBusinessLogService.record("MATERIAL_SUBMISSION", materialFile.getSubmissionId(), "文件替换", getLoginName(), "替换材料文件：" + materialFile.getOriginalName());
            }
            return toAjax(rows);
        }
        catch (Exception e)
        {
            return error(e.getMessage());
        }
    }

    @RequiresPermissions("edu:materialFile:remove")
    @Log(title = "材料附件", businessType = BusinessType.DELETE)
    @PostMapping("/remove/{fileId}")
    @ResponseBody
    public AjaxResult remove(@PathVariable("fileId") Long fileId)
    {
        boolean staff = isEduStaff() || ShiroUtils.isAdmin();
        if (!eduMaterialFileService.canManageFile(fileId, getLoginName(), staff))
        {
            return error("无权操作该材料文件。");
        }
        EduMaterialFile materialFile = eduMaterialFileService.selectEduMaterialFileById(fileId);
        int rows = eduMaterialFileService.deleteEduMaterialFileById(fileId, getLoginName());
        if (rows > 0 && materialFile != null)
        {
            eduBusinessLogService.record("MATERIAL_SUBMISSION", materialFile.getSubmissionId(), "文件删除", getLoginName(), "删除材料文件：" + materialFile.getOriginalName());
        }
        return toAjax(rows);
    }

    private boolean isEduStaff()
    {
        return SecurityUtils.getSubject().isPermitted("edu:materialSubmission:audit")
                || SecurityUtils.getSubject().isPermitted("edu:materialSubmission:archive");
    }
}
