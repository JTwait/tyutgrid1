package com.ruoyi.newModule.mapper;

import java.util.List;
import com.ruoyi.newModule.domain.SysTestWind;

/**
 * 点预测Mapper接口
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public interface SysTestWindMapper 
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
     * 删除点预测
     * 
     * @param id 点预测主键
     * @return 结果
     */
    public int deleteSysTestWindById(Integer id);

    /**
     * 批量删除点预测
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysTestWindByIds(Integer[] ids);
}
