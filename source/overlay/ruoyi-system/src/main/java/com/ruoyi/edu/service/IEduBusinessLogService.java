package com.ruoyi.edu.service;

import java.util.List;
import com.ruoyi.edu.domain.EduBusinessLog;

/**
 * 教务业务办理记录 服务层
 *
 * @author ruoyi
 */
public interface IEduBusinessLogService
{
    public List<EduBusinessLog> selectEduBusinessLogList(EduBusinessLog eduBusinessLog);

    public int insertEduBusinessLog(EduBusinessLog eduBusinessLog);

    public int record(String businessType, Long businessId, String actionType, String operator, String actionDesc);
}
