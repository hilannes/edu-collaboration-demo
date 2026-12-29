package com.ruoyi.edu.mapper;

import java.util.List;
import com.ruoyi.edu.domain.EduArchive;

/**
 * 教务处资料档案 数据层
 *
 * @author ruoyi
 */
public interface EduArchiveMapper
{
    public List<EduArchive> selectEduArchiveList(EduArchive eduArchive);

    public EduArchive selectEduArchiveById(Long archiveId);

    public int insertEduArchive(EduArchive eduArchive);

    public int updateEduArchive(EduArchive eduArchive);

    public int deleteEduArchiveByIds(Long[] archiveIds);
}
