package com.ruoyi.newModule.service;

import java.util.List;
import com.ruoyi.newModule.domain.SysTestWind;

/**
 * 点预测Service接口
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public interface ISysTestWindService 
{
    /**
     * 查询点预测
     * 
     * @param id 点预测主键
     * @return 点预测
     */
    public SysTestWind selectSysTestWindById(Integer id);

    /**
     * 查询点预测列表
     * 
     * @param sysTestWind 点预测
     * @return 点预测集合
     */
    public List<SysTestWind> selectSysTestWindList(SysTestWind sysTestWind);

    /**
     * 新增点预测
     * 
     * @param sysTestWind 点预测
     * @return 结果
     */
    public int insertSysTestWind(SysTestWind sysTestWind);

    /**
     * 修改点预测
     * 
     * @param sysTestWind 点预测
     * @return 结果
     */
    public int updateSysTestWind(SysTestWind sysTestWind);

    /**
     * 批量删除点预测
     * 
     * @param ids 需要删除的点预测主键集合
     * @return 结果
     */
    public int deleteSysTestWindByIds(Integer[] ids);

    /**
     * 删除点预测信息
     * 
     * @param id 点预测主键
     * @return 结果
     */
    public int deleteSysTestWindById(Integer id);
}
