package com.ruoyi.newModule.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.SysWindMapper;
import com.ruoyi.newModule.domain.SysWind;
import com.ruoyi.newModule.service.ISysWindService;

/**
 * 风电历史数据Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
@Service
public class SysWindServiceImpl implements ISysWindService 
{
    @Autowired
    private SysWindMapper sysWindMapper;

    /**
     * 查询风电历史数据
     * 
     * @param TIME 风电历史数据主键
     * @return 风电历史数据
     */
    @Override
    public SysWind selectSysWindByTIME(Date TIME)
    {
        return sysWindMapper.selectSysWindByTIME(TIME);
    }

    /**
     * 查询风电历史数据列表
     * 
     * @param sysWind 风电历史数据
     * @return 风电历史数据
     */
    @Override
    public List<SysWind> selectSysWindList(SysWind sysWind)
    {
        return sysWindMapper.selectSysWindList(sysWind);
    }

    /**
     * 新增风电历史数据
     * 
     * @param sysWind 风电历史数据
     * @return 结果
     */
    @Override
    public int insertSysWind(SysWind sysWind)
    {
        return sysWindMapper.insertSysWind(sysWind);
    }

    /**
     * 修改风电历史数据
     * 
     * @param sysWind 风电历史数据
     * @return 结果
     */
    @Override
    public int updateSysWind(SysWind sysWind)
    {
        return sysWindMapper.updateSysWind(sysWind);
    }

    /**
     * 批量删除风电历史数据
     * 
     * @param TIMEs 需要删除的风电历史数据主键
     * @return 结果
     */
    @Override
    public int deleteSysWindByTIMEs(Date[] TIMEs)
    {
        return sysWindMapper.deleteSysWindByTIMEs(TIMEs);
    }

    /**
     * 删除风电历史数据信息
     * 
     * @param TIME 风电历史数据主键
     * @return 结果
     */
    @Override
    public int deleteSysWindByTIME(Date TIME)
    {
        return sysWindMapper.deleteSysWindByTIME(TIME);
    }
}
