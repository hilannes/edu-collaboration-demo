package com.ruoyi.edu.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.edu.domain.EduMaterialBatch;
import com.ruoyi.edu.mapper.EduMaterialBatchMapper;
import com.ruoyi.edu.mapper.EduMaterialSubmissionMapper;
import com.ruoyi.edu.service.IEduMaterialBatchService;

/**
 * 材料申报批次 服务层处理
 *
 * @author ruoyi
 */
@Service
public class EduMaterialBatchServiceImpl implements IEduMaterialBatchService
{
    @Autowired
    private EduMaterialBatchMapper eduMaterialBatchMapper;

    @Autowired
    private EduMaterialSubmissionMapper eduMaterialSubmissionMapper;

    @Override
    public List<EduMaterialBatch> selectEduMaterialBatchList(EduMaterialBatch eduMaterialBatch)
    {
        return eduMaterialBatchMapper.selectEduMaterialBatchList(eduMaterialBatch);
    }

    @Override
    public List<EduMaterialBatch> selectEduMaterialBatchActiveList()
    {
        return eduMaterialBatchMapper.selectEduMaterialBatchActiveList();
    }

    @Override
    public EduMaterialBatch selectEduMaterialBatchById(Long batchId)
    {
        return eduMaterialBatchMapper.selectEduMaterialBatchById(batchId);
    }

    @Override
    public int insertEduMaterialBatch(EduMaterialBatch eduMaterialBatch)
    {
        return eduMaterialBatchMapper.insertEduMaterialBatch(eduMaterialBatch);
    }

    @Override
    public int updateEduMaterialBatch(EduMaterialBatch eduMaterialBatch)
    {
        return eduMaterialBatchMapper.updateEduMaterialBatch(eduMaterialBatch);
    }

    @Override
    public int deleteEduMaterialBatchByIds(String ids)
    {
        Long[] batchIds = Convert.toLongArray(ids);
        for (Long batchId : batchIds)
        {
            EduMaterialBatch batch = selectEduMaterialBatchById(batchId);
            if (eduMaterialSubmissionMapper.countSubmissionByBatchId(batchId) > 0)
            {
                throw new ServiceException(String.format("%1$s已有提交记录，不能删除", batch.getBatchTitle()));
            }
        }
        return eduMaterialBatchMapper.deleteEduMaterialBatchByIds(batchIds);
    }
}
