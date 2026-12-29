package com.ruoyi.edu.service;

import java.util.List;
import com.ruoyi.edu.domain.EduNoticeReceipt;

/**
 * 教务处通知回执 服务层
 *
 * @author ruoyi
 */
public interface IEduNoticeReceiptService
{
    public List<EduNoticeReceipt> selectEduNoticeReceiptList(EduNoticeReceipt eduNoticeReceipt);

    public EduNoticeReceipt selectEduNoticeReceiptById(Long receiptId);

    public int insertEduNoticeReceipt(EduNoticeReceipt eduNoticeReceipt);

    public int updateEduNoticeReceipt(EduNoticeReceipt eduNoticeReceipt);

    public int markRead(Long receiptId);

    public int submitReceipt(Long receiptId, String receiptContent);

    public int urgeReceipt(Long receiptId);

    public int markOverdue(Long receiptId);

    public int deleteEduNoticeReceiptByIds(String ids);
}
