package com.ruoyi.edu.service;

import java.util.List;
import com.ruoyi.edu.domain.EduMaterialBatch;

/**
 * 材料申报批次 服务层
 *
 * @author ruoyi
 */
public interface IEduMaterialBatchService
{
    public List<EduMaterialBatch> selectEduMaterialBatchList(EduMaterialBatch eduMaterialBatch);

    public List<EduMaterialBatch> selectEduMaterialBatchActiveList();

    public EduMaterialBatch selectEduMaterialBatchById(Long batchId);

    public int insertEduMaterialBatch(EduMaterialBatch eduMaterialBatch);

    public int updateEduMaterialBatch(EduMaterialBatch eduMaterialBatch);

    public int deleteEduMaterialBatchByIds(String ids);
}
