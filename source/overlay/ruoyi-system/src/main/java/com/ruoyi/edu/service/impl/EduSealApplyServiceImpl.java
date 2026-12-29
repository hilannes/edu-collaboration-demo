package com.ruoyi.edu.service.impl;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.edu.domain.EduSealApply;
import com.ruoyi.edu.mapper.EduSealApplyMapper;
import com.ruoyi.edu.service.IEduSealApplyService;

/**
 * 教务处用印申请 服务层处理
 *
 * @author ruoyi
 */
@Service
public class EduSealApplyServiceImpl implements IEduSealApplyService
{
    @Autowired
    private EduSealApplyMapper eduSealApplyMapper;

    @Override
    public List<EduSealApply> selectEduSealApplyList(EduSealApply eduSealApply)
    {
        return eduSealApplyMapper.selectEduSealApplyList(eduSealApply);
    }

    @Override
    public EduSealApply selectEduSealApplyById(Long applyId)
    {
        EduSealApply apply = eduSealApplyMapper.selectEduSealApplyById(applyId);
        if (apply != null && ("3".equals(apply.getAuditStatus()) || "4".equals(apply.getAuditStatus())))
        {
            apply.setLetterContent(generateLetterContent(apply));
        }
        return apply;
    }

    @Override
    public int insertEduSealApply(EduSealApply eduSealApply)
    {
        if (eduSealApply.getApplyTime() == null)
        {
            eduSealApply.setApplyTime(new Date());
        }
        if (StringUtils.isEmpty(eduSealApply.getAuditStatus()))
        {
            eduSealApply.setAuditStatus("1");
        }
        return eduSealApplyMapper.insertEduSealApply(eduSealApply);
    }

    @Override
    public int updateEduSealApply(EduSealApply eduSealApply)
    {
        return eduSealApplyMapper.updateEduSealApply(eduSealApply);
    }

    @Override
    public int approveEduSealApply(Long applyId, String auditBy)
    {
        EduSealApply apply = selectEduSealApplyById(applyId);
        if (apply == null)
        {
            throw new ServiceException("用印申请不存在");
        }
        apply.setAuditStatus("3");
        apply.setAuditBy(auditBy);
        Date now = new Date();
        apply.setAuditTime(now);
        apply.setReturnReason("");
        apply.setLetterCode(generateLetterCode(apply));
        apply.setLetterGenerateTime(now);
        if (apply.getValidUntil() == null)
        {
            apply.setValidUntil(daysAfter(now, 30));
        }
        apply.setLetterContent(generateLetterContent(apply));
        apply.setReportUrl("/edu/seal/letter/" + applyId);
        return eduSealApplyMapper.updateEduSealApply(apply);
    }

    @Override
    public int returnEduSealApply(Long applyId, String auditBy, String returnReason)
    {
        if (StringUtils.isEmpty(returnReason))
        {
            throw new ServiceException("退回原因不能为空");
        }
        EduSealApply apply = selectEduSealApplyById(applyId);
        if (apply == null)
        {
            throw new ServiceException("用印申请不存在");
        }
        apply.setAuditStatus("2");
        apply.setAuditBy(auditBy);
        apply.setAuditTime(new Date());
        apply.setReturnReason(returnReason);
        return eduSealApplyMapper.updateEduSealApply(apply);
    }

    @Override
    public int sealEduSealApply(Long applyId, String sealManager)
    {
        EduSealApply apply = selectEduSealApplyById(applyId);
        if (apply == null)
        {
            throw new ServiceException("用印申请不存在");
        }
        if (!"3".equals(apply.getAuditStatus()) && !"4".equals(apply.getAuditStatus()))
        {
            throw new ServiceException("申请审核通过后才能登记领取/办理");
        }
        apply.setAuditStatus("4");
        apply.setSealManager(sealManager);
        apply.setSealTime(new Date());
        apply.setPickupTime(new Date());
        return eduSealApplyMapper.updateEduSealApply(apply);
    }

    @Override
    public int deleteEduSealApplyByIds(String ids)
    {
        return eduSealApplyMapper.deleteEduSealApplyByIds(Convert.toLongArray(ids));
    }

    private String generateLetterCode(EduSealApply apply)
    {
        String date = new SimpleDateFormat("yyyyMMdd").format(new Date());
        return "JWXT-" + date + "-" + String.format("%04d", apply.getApplyId());
    }

    private String generateLetterContent(EduSealApply apply)
    {
        String receiveUnit = defaultText(apply.getReceiveUnit(), "有关单位");
        String orgName = defaultText(apply.getOrgName(), "相关学院");
        String applicant = defaultText(apply.getApplicant(), "申请人");
        String handleItem = defaultText(apply.getHandleItem(), defaultText(apply.getUseReason(), "办理相关事项"));
        String materialName = defaultText(apply.getMaterialName(), "相关材料");
        String copies = apply.getCopies() == null ? "若干" : String.valueOf(apply.getCopies());
        String purpose = defaultText(apply.getPurposeDesc(), defaultText(apply.getUseReason(), "用于教务相关业务办理"));
        String generateDate = apply.getLetterGenerateTime() == null
                ? new SimpleDateFormat("yyyy年MM月dd日").format(new Date())
                : new SimpleDateFormat("yyyy年MM月dd日").format(apply.getLetterGenerateTime());
        String validDate = apply.getValidUntil() == null
                ? new SimpleDateFormat("yyyy年MM月dd日").format(daysAfter(new Date(), 30))
                : new SimpleDateFormat("yyyy年MM月dd日").format(apply.getValidUntil());
        String letterCode = defaultText(apply.getLetterCode(), generateLetterCode(apply));
        return receiveUnit + "：\n\n"
                + "兹介绍我校" + orgName + applicant + "同志办理" + handleItem + "相关事宜，"
                + "所涉材料为《" + materialName + "》，共" + copies + "份，用途为：" + purpose + "。\n\n"
                + "请予接洽。\n\n"
                + "教务处\n"
                + generateDate + "\n\n"
                + "编号：" + letterCode + "\n"
                + "有效期至：" + validDate;
    }

    private Date daysAfter(Date date, int days)
    {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, days);
        return calendar.getTime();
    }

    private String defaultText(String value, String defaultValue)
    {
        return StringUtils.isEmpty(value) ? defaultValue : value;
    }
}
