package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.SysReliMapper;
import com.ruoyi.newModule.domain.SysReli;
import com.ruoyi.newModule.service.ISysReliService;

/**
 * 相关性分析Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
@Service
public class SysReliServiceImpl implements ISysReliService 
{
    @Autowired
    private SysReliMapper sysReliMapper;

    /**
     * 查询相关性分析
     * 
     * @param WS10 相关性分析主键
     * @return 相关性分析
     */
    @Override
    public SysReli selectSysReliByWS10(String WS10)
    {
        return sysReliMapper.selectSysReliByWS10(WS10);
    }

    /**
     * 查询相关性分析列表
     * 
     * @param sysReli 相关性分析
     * @return 相关性分析
     */
    @Override
    public List<SysReli> selectSysReliList(SysReli sysReli)
    {
        return sysReliMapper.selectSysReliList(sysReli);
    }

    /**
     * 新增相关性分析
     * 
     * @param sysReli 相关性分析
     * @return 结果
     */
    @Override
    public int insertSysReli(SysReli sysReli)
    {
        return sysReliMapper.insertSysReli(sysReli);
    }

    /**
     * 修改相关性分析
     * 
     * @param sysReli 相关性分析
     * @return 结果
     */
    @Override
    public int updateSysReli(SysReli sysReli)
    {
        return sysReliMapper.updateSysReli(sysReli);
    }

    /**
     * 批量删除相关性分析
     * 
     * @param WS10s 需要删除的相关性分析主键
     * @return 结果
     */
    @Override
    public int deleteSysReliByWS10s(String[] WS10s)
    {
        return sysReliMapper.deleteSysReliByWS10s(WS10s);
    }

    /**
     * 删除相关性分析信息
     * 
     * @param WS10 相关性分析主键
     * @return 结果
     */
    @Override
    public int deleteSysReliByWS10(String WS10)
    {
        return sysReliMapper.deleteSysReliByWS10(WS10);
    }
}
