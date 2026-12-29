package com.ruoyi.edu.mapper;

import java.util.List;
import com.ruoyi.edu.domain.EduBusinessLog;

/**
 * 教务业务办理记录 数据层
 *
 * @author ruoyi
 */
public interface EduBusinessLogMapper
{
    public List<EduBusinessLog> selectEduBusinessLogList(EduBusinessLog eduBusinessLog);

    public int insertEduBusinessLog(EduBusinessLog eduBusinessLog);
}
