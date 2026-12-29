package com.ruoyi.edu.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.edu.domain.EduArchive;
import com.ruoyi.edu.mapper.EduArchiveMapper;
import com.ruoyi.edu.service.IEduArchiveService;

/**
 * 教务处资料档案 服务层处理
 *
 * @author ruoyi
 */
@Service
public class EduArchiveServiceImpl implements IEduArchiveService
{
    @Autowired
    private EduArchiveMapper eduArchiveMapper;

    @Override
    public List<EduArchive> selectEduArchiveList(EduArchive eduArchive)
    {
        return eduArchiveMapper.selectEduArchiveList(eduArchive);
    }

    @Override
    public EduArchive selectEduArchiveById(Long archiveId)
    {
        return eduArchiveMapper.selectEduArchiveById(archiveId);
    }

    @Override
    public int insertEduArchive(EduArchive eduArchive)
    {
        if (StringUtils.isEmpty(eduArchive.getStatus()))
        {
            eduArchive.setStatus("0");
        }
        return eduArchiveMapper.insertEduArchive(eduArchive);
    }

    @Override
    public int updateEduArchive(EduArchive eduArchive)
    {
        return eduArchiveMapper.updateEduArchive(eduArchive);
    }

    @Override
    public int finishEduArchive(Long archiveId, String archiveCode)
    {
        EduArchive archive = selectEduArchiveById(archiveId);
        if (archive == null)
        {
            throw new ServiceException("档案记录不存在");
        }
        if (StringUtils.isNotEmpty(archiveCode))
        {
            archive.setArchiveCode(archiveCode);
        }
        archive.setStatus("1");
        archive.setArchiveTime(new Date());
        return eduArchiveMapper.updateEduArchive(archive);
    }

    @Override
    public int markSupplement(Long archiveId)
    {
        EduArchive archive = selectEduArchiveById(archiveId);
        if (archive == null)
        {
            throw new ServiceException("档案记录不存在");
        }
        archive.setStatus("2");
        return eduArchiveMapper.updateEduArchive(archive);
    }

    @Override
    public int deleteEduArchiveByIds(String ids)
    {
        return eduArchiveMapper.deleteEduArchiveByIds(Convert.toLongArray(ids));
    }
}
