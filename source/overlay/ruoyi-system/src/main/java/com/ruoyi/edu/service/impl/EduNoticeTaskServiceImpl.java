package com.ruoyi.edu.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.edu.domain.EduNoticeReceipt;
import com.ruoyi.edu.domain.EduNoticeTask;
import com.ruoyi.edu.domain.EduOrg;
import com.ruoyi.edu.mapper.EduNoticeReceiptMapper;
import com.ruoyi.edu.mapper.EduNoticeTaskMapper;
import com.ruoyi.edu.service.IEduNoticeTaskService;
import com.ruoyi.edu.service.IEduOrgService;

/**
 * 教务处通知任务 服务层处理
 *
 * @author ruoyi
 */
@Service
public class EduNoticeTaskServiceImpl implements IEduNoticeTaskService
{
    @Autowired
    private EduNoticeTaskMapper eduNoticeTaskMapper;

    @Autowired
    private EduNoticeReceiptMapper eduNoticeReceiptMapper;

    @Autowired
    private IEduOrgService eduOrgService;

    @Override
    public List<EduNoticeTask> selectEduNoticeTaskList(EduNoticeTask eduNoticeTask)
    {
        return eduNoticeTaskMapper.selectEduNoticeTaskList(eduNoticeTask);
    }

    @Override
    public EduNoticeTask selectEduNoticeTaskById(Long noticeId)
    {
        return eduNoticeTaskMapper.selectEduNoticeTaskById(noticeId);
    }

    @Override
    public int insertEduNoticeTask(EduNoticeTask eduNoticeTask)
    {
        if (StringUtils.isEmpty(eduNoticeTask.getStatus()))
        {
            eduNoticeTask.setStatus("0");
        }
        return eduNoticeTaskMapper.insertEduNoticeTask(eduNoticeTask);
    }

    @Override
    public int updateEduNoticeTask(EduNoticeTask eduNoticeTask)
    {
        return eduNoticeTaskMapper.updateEduNoticeTask(eduNoticeTask);
    }

    @Override
    public int publishEduNoticeTask(Long noticeId, String loginName)
    {
        EduNoticeTask notice = selectEduNoticeTaskById(noticeId);
        if (notice == null)
        {
            throw new ServiceException("通知任务不存在");
        }
        notice.setStatus("1");
        if (notice.getPublishTime() == null)
        {
            notice.setPublishTime(new Date());
        }
        notice.setUpdateBy(loginName);
        int rows = eduNoticeTaskMapper.updateEduNoticeTask(notice);

        EduNoticeReceipt query = new EduNoticeReceipt();
        query.setNoticeId(noticeId);
        List<EduNoticeReceipt> exists = eduNoticeReceiptMapper.selectEduNoticeReceiptList(query);
        if (exists.isEmpty())
        {
            List<EduOrg> orgs = eduOrgService.selectEduOrgAll();
            for (EduOrg org : orgs)
            {
                EduNoticeReceipt receipt = new EduNoticeReceipt();
                receipt.setNoticeId(noticeId);
                receipt.setOrgId(org.getOrgId());
                receipt.setReceiver(org.getLeader());
                receipt.setReadStatus("0");
                receipt.setReceiptStatus("0");
                receipt.setUrgeCount(0);
                receipt.setCreateBy(loginName);
                eduNoticeReceiptMapper.insertEduNoticeReceipt(receipt);
            }
        }
        return rows;
    }

    @Override
    public int closeEduNoticeTask(Long noticeId)
    {
        EduNoticeTask notice = selectEduNoticeTaskById(noticeId);
        if (notice == null)
        {
            throw new ServiceException("通知任务不存在");
        }
        notice.setStatus("2");
        return eduNoticeTaskMapper.updateEduNoticeTask(notice);
    }

    @Override
    public int deleteEduNoticeTaskByIds(String ids)
    {
        Long[] noticeIds = Convert.toLongArray(ids);
        eduNoticeReceiptMapper.deleteEduNoticeReceiptByNoticeIds(noticeIds);
        return eduNoticeTaskMapper.deleteEduNoticeTaskByIds(noticeIds);
    }
}
