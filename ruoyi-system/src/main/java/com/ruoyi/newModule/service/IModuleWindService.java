package com.ruoyi.newModule.service;

import java.util.List;
import com.ruoyi.newModule.domain.ModuleWind;

/**
 * 风电历史数据Service接口
 * 
 * @author ruoyi
 * @date 2024-09-24
 */
public interface IModuleWindService 
{
    /**
     * 查询风电历史数据
     * 
     * @param id 风电历史数据主键
     * @return 风电历史数据
     */
    public ModuleWind selectModuleWindById(Integer id);

    /**
     * 查询风电历史数据列表
     * 
     * @param moduleWind 风电历史数据
     * @return 风电历史数据集合
     */
    public List<ModuleWind> selectModuleWindList(ModuleWind moduleWind);

    /**
     * 新增风电历史数据
     * 
     * @param moduleWind 风电历史数据
     * @return 结果
     */
    public int insertModuleWind(ModuleWind moduleWind);

    /**
     * 修改风电历史数据
     * 
     * @param moduleWind 风电历史数据
     * @return 结果
     */
    public int updateModuleWind(ModuleWind moduleWind);

    /**
     * 批量删除风电历史数据
     * 
     * @param ids 需要删除的风电历史数据主键集合
     * @return 结果
     */
    public int deleteModuleWindByIds(Integer[] ids);

    /**
     * 删除风电历史数据信息
     * 
     * @param id 风电历史数据主键
     * @return 结果
     */
    public int deleteModuleWindById(Integer id);
}
