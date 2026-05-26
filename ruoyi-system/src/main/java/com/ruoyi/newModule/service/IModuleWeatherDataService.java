package com.ruoyi.newModule.service;

import java.util.List;
import com.ruoyi.newModule.domain.ModuleWeatherData;

/**
 * 光伏风电负荷气象数据Service接口
 * 
 * @author ruoyi
 * @date 2025-01-20
 */
public interface IModuleWeatherDataService 
{
    /**
     * 查询光伏风电负荷气象数据
     * 
     * @param id 光伏风电负荷气象数据主键
     * @return 光伏风电负荷气象数据
     */
    public ModuleWeatherData selectModuleWeatherDataById(Long id);

    /**
     * 查询光伏风电负荷气象数据列表
     * 
     * @param moduleWeatherData 光伏风电负荷气象数据
     * @return 光伏风电负荷气象数据集合
     */
    public List<ModuleWeatherData> selectModuleWeatherDataList(ModuleWeatherData moduleWeatherData);

    /**
     * 新增光伏风电负荷气象数据
     * 
     * @param moduleWeatherData 光伏风电负荷气象数据
     * @return 结果
     */
    public int insertModuleWeatherData(ModuleWeatherData moduleWeatherData);

    /**
     * 修改光伏风电负荷气象数据
     * 
     * @param moduleWeatherData 光伏风电负荷气象数据
     * @return 结果
     */
    public int updateModuleWeatherData(ModuleWeatherData moduleWeatherData);

    /**
     * 批量删除光伏风电负荷气象数据
     * 
     * @param ids 需要删除的光伏风电负荷气象数据主键集合
     * @return 结果
     */
    public int deleteModuleWeatherDataByIds(Long[] ids);

    /**
     * 删除光伏风电负荷气象数据信息
     * 
     * @param id 光伏风电负荷气象数据主键
     * @return 结果
     */
    public int deleteModuleWeatherDataById(Long id);
}
