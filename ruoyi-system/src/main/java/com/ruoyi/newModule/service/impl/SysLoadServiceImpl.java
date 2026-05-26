package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.SysLoadMapper;
import com.ruoyi.newModule.domain.SysLoad;
import com.ruoyi.newModule.service.ISysLoadService;

/**
 * 负荷Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
@Service
public class SysLoadServiceImpl implements ISysLoadService 
{
    @Autowired
    private SysLoadMapper sysLoadMapper;

    /**
     * 查询负荷
     * 
     * @param id 负荷主键
     * @return 负荷
     */
    @Override
    public SysLoad selectSysLoadById(Integer id)
    {
        return sysLoadMapper.selectSysLoadById(id);
    }

    /**
     * 查询负荷列表
     * 
     * @param sysLoad 负荷
     * @return 负荷
     */
    @Override
    public List<SysLoad> selectSysLoadList(SysLoad sysLoad)
    {
        return sysLoadMapper.selectSysLoadList(sysLoad);
    }

    /**
     * 新增负荷
     * 
     * @param sysLoad 负荷
     * @return 结果
     */
    @Override
    public int insertSysLoad(SysLoad sysLoad)
    {
        return sysLoadMapper.insertSysLoad(sysLoad);
    }

    /**
     * 修改负荷
     * 
     * @param sysLoad 负荷
     * @return 结果
     */
    @Override
    public int updateSysLoad(SysLoad sysLoad)
    {
        return sysLoadMapper.updateSysLoad(sysLoad);
    }

    /**
     * 批量删除负荷
     * 
     * @param ids 需要删除的负荷主键
     * @return 结果
     */
    @Override
    public int deleteSysLoadByIds(Integer[] ids)
    {
        return sysLoadMapper.deleteSysLoadByIds(ids);
    }

    /**
     * 删除负荷信息
     * 
     * @param id 负荷主键
     * @return 结果
     */
    @Override
    public int deleteSysLoadById(Integer id)
    {
        return sysLoadMapper.deleteSysLoadById(id);
    }
}
