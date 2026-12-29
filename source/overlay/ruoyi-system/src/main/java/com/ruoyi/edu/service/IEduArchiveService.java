package com.ruoyi.edu.service;

import java.util.List;
import com.ruoyi.edu.domain.EduArchive;

/**
 * 教务处资料档案 服务层
 *
 * @author ruoyi
 */
public interface IEduArchiveService
{
    public List<EduArchive> selectEduArchiveList(EduArchive eduArchive);

    public EduArchive selectEduArchiveById(Long archiveId);

    public int insertEduArchive(EduArchive eduArchive);

    public int updateEduArchive(EduArchive eduArchive);

    public int finishEduArchive(Long archiveId, String archiveCode);

    public int markSupplement(Long archiveId);

    public int deleteEduArchiveByIds(String ids);
}
