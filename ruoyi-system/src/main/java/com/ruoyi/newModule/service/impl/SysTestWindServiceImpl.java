package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.SysTestWindMapper;
import com.ruoyi.newModule.domain.SysTestWind;
import com.ruoyi.newModule.service.ISysTestWindService;

/**
 * 点预测Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
@Service
public class SysTestWindServiceImpl implements ISysTestWindService 
{
    @Autowired
    private SysTestWindMapper sysTestWindMapper;

    /**
     * 查询点预测
     * 
     * @param id 点预测主键
     * @return 点预测
     */
    @Override
    public SysTestWind selectSysTestWindById(Integer id)
    {
        return sysTestWindMapper.selectSysTestWindById(id);
    }

    /**
     * 查询点预测列表
     * 
     * @param sysTestWind 点预测
     * @return 点预测
     */
    @Override
    public List<SysTestWind> selectSysTestWindList(SysTestWind sysTestWind)
    {
        return sysTestWindMapper.selectSysTestWindList(sysTestWind);
    }

    /**
     * 新增点预测
     * 
     * @param sysTestWind 点预测
     * @return 结果
     */
    @Override
    public int insertSysTestWind(SysTestWind sysTestWind)
    {
        return sysTestWindMapper.insertSysTestWind(sysTestWind);
    }

    /**
     * 修改点预测
     * 
     * @param sysTestWind 点预测
     * @return 结果
     */
    @Override
    public int updateSysTestWind(SysTestWind sysTestWind)
    {
        return sysTestWindMapper.updateSysTestWind(sysTestWind);
    }

    /**
     * 批量删除点预测
     * 
     * @param ids 需要删除的点预测主键
     * @return 结果
     */
    @Override
    public int deleteSysTestWindByIds(Integer[] ids)
    {
        return sysTestWindMapper.deleteSysTestWindByIds(ids);
    }

    /**
     * 删除点预测信息
     * 
     * @param id 点预测主键
     * @return 结果
     */
    @Override
    public int deleteSysTestWindById(Integer id)
    {
        return sysTestWindMapper.deleteSysTestWindById(id);
    }
}
