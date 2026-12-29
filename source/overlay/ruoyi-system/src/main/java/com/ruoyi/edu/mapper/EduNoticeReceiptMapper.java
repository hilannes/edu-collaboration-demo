package com.ruoyi.edu.mapper;

import java.util.List;
import com.ruoyi.edu.domain.EduNoticeReceipt;

/**
 * 教务处通知回执 数据层
 *
 * @author ruoyi
 */
public interface EduNoticeReceiptMapper
{
    public List<EduNoticeReceipt> selectEduNoticeReceiptList(EduNoticeReceipt eduNoticeReceipt);

    public EduNoticeReceipt selectEduNoticeReceiptById(Long receiptId);

    public int insertEduNoticeReceipt(EduNoticeReceipt eduNoticeReceipt);

    public int updateEduNoticeReceipt(EduNoticeReceipt eduNoticeReceipt);

    public int deleteEduNoticeReceiptByIds(Long[] receiptIds);

    public int deleteEduNoticeReceiptByNoticeIds(Long[] noticeIds);
}
