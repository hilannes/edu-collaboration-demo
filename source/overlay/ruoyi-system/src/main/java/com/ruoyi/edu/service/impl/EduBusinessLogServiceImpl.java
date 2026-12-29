package com.ruoyi.edu.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.edu.domain.EduBusinessLog;
import com.ruoyi.edu.mapper.EduBusinessLogMapper;
import com.ruoyi.edu.service.IEduBusinessLogService;

/**
 * 教务业务办理记录 服务层处理
 *
 * @author ruoyi
 */
@Service
public class EduBusinessLogServiceImpl implements IEduBusinessLogService
{
    @Autowired
    private EduBusinessLogMapper eduBusinessLogMapper;

    @Override
    public List<EduBusinessLog> selectEduBusinessLogList(EduBusinessLog eduBusinessLog)
    {
        return eduBusinessLogMapper.selectEduBusinessLogList(eduBusinessLog);
    }

    @Override
    public int insertEduBusinessLog(EduBusinessLog eduBusinessLog)
    {
        if (eduBusinessLog.getOperateTime() == null)
        {
            eduBusinessLog.setOperateTime(new Date());
        }
        if (StringUtils.isEmpty(eduBusinessLog.getOperator()))
        {
            eduBusinessLog.setOperator("system");
        }
        return eduBusinessLogMapper.insertEduBusinessLog(eduBusinessLog);
    }

    @Override
    public int record(String businessType, Long businessId, String actionType, String operator, String actionDesc)
    {
        EduBusinessLog log = new EduBusinessLog();
        log.setBusinessType(businessType);
        log.setBusinessId(businessId);
        log.setActionType(actionType);
        log.setOperator(operator);
        log.setActionDesc(actionDesc);
        return insertEduBusinessLog(log);
    }
}
