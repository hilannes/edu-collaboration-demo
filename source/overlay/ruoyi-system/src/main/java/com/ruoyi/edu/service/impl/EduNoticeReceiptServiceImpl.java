package com.ruoyi.edu.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.edu.domain.EduNoticeReceipt;
import com.ruoyi.edu.mapper.EduNoticeReceiptMapper;
import com.ruoyi.edu.service.IEduNoticeReceiptService;

/**
 * 教务处通知回执 服务层处理
 *
 * @author ruoyi
 */
@Service
public class EduNoticeReceiptServiceImpl implements IEduNoticeReceiptService
{
    @Autowired
    private EduNoticeReceiptMapper eduNoticeReceiptMapper;

    @Override
    public List<EduNoticeReceipt> selectEduNoticeReceiptList(EduNoticeReceipt eduNoticeReceipt)
    {
        return eduNoticeReceiptMapper.selectEduNoticeReceiptList(eduNoticeReceipt);
    }

    @Override
    public EduNoticeReceipt selectEduNoticeReceiptById(Long receiptId)
    {
        return eduNoticeReceiptMapper.selectEduNoticeReceiptById(receiptId);
    }

    @Override
    public int insertEduNoticeReceipt(EduNoticeReceipt eduNoticeReceipt)
    {
        if (StringUtils.isEmpty(eduNoticeReceipt.getReadStatus()))
        {
            eduNoticeReceipt.setReadStatus("0");
        }
        if (StringUtils.isEmpty(eduNoticeReceipt.getReceiptStatus()))
        {
            eduNoticeReceipt.setReceiptStatus("0");
        }
        if (eduNoticeReceipt.getUrgeCount() == null)
        {
            eduNoticeReceipt.setUrgeCount(0);
        }
        return eduNoticeReceiptMapper.insertEduNoticeReceipt(eduNoticeReceipt);
    }

    @Override
    public int updateEduNoticeReceipt(EduNoticeReceipt eduNoticeReceipt)
    {
        return eduNoticeReceiptMapper.updateEduNoticeReceipt(eduNoticeReceipt);
    }

    @Override
    public int markRead(Long receiptId)
    {
        EduNoticeReceipt receipt = selectEduNoticeReceiptById(receiptId);
        if (receipt == null)
        {
            throw new ServiceException("通知回执不存在");
        }
        receipt.setReadStatus("1");
        receipt.setReadTime(new Date());
        return eduNoticeReceiptMapper.updateEduNoticeReceipt(receipt);
    }

    @Override
    public int submitReceipt(Long receiptId, String receiptContent)
    {
        EduNoticeReceipt receipt = selectEduNoticeReceiptById(receiptId);
        if (receipt == null)
        {
            throw new ServiceException("通知回执不存在");
        }
        receipt.setReadStatus("1");
        if (receipt.getReadTime() == null)
        {
            receipt.setReadTime(new Date());
        }
        receipt.setReceiptStatus("1");
        receipt.setReceiptTime(new Date());
        receipt.setReceiptContent(receiptContent);
        return eduNoticeReceiptMapper.updateEduNoticeReceipt(receipt);
    }

    @Override
    public int urgeReceipt(Long receiptId)
    {
        EduNoticeReceipt receipt = selectEduNoticeReceiptById(receiptId);
        if (receipt == null)
        {
            throw new ServiceException("通知回执不存在");
        }
        receipt.setUrgeCount(receipt.getUrgeCount() == null ? 1 : receipt.getUrgeCount() + 1);
        receipt.setLastUrgeTime(new Date());
        return eduNoticeReceiptMapper.updateEduNoticeReceipt(receipt);
    }

    @Override
    public int markOverdue(Long receiptId)
    {
        EduNoticeReceipt receipt = selectEduNoticeReceiptById(receiptId);
        if (receipt == null)
        {
            throw new ServiceException("通知回执不存在");
        }
        if (!"1".equals(receipt.getReceiptStatus()))
        {
            receipt.setReceiptStatus("2");
        }
        return eduNoticeReceiptMapper.updateEduNoticeReceipt(receipt);
    }

    @Override
    public int deleteEduNoticeReceiptByIds(String ids)
    {
        return eduNoticeReceiptMapper.deleteEduNoticeReceiptByIds(Convert.toLongArray(ids));
    }
}
