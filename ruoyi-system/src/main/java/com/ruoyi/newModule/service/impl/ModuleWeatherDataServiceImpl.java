package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.ModuleWeatherDataMapper;
import com.ruoyi.newModule.domain.ModuleWeatherData;
import com.ruoyi.newModule.service.IModuleWeatherDataService;

/**
 * 光伏风电负荷气象数据Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-01-20
 */
@Service
public class ModuleWeatherDataServiceImpl implements IModuleWeatherDataService 
{
    @Autowired
    private ModuleWeatherDataMapper moduleWeatherDataMapper;

    /**
     * 查询光伏风电负荷气象数据
     * 
     * @param id 光伏风电负荷气象数据主键
     * @return 光伏风电负荷气象数据
     */
    @Override
    public ModuleWeatherData selectModuleWeatherDataById(Long id)
    {
        return moduleWeatherDataMapper.selectModuleWeatherDataById(id);
    }

    /**
     * 查询光伏风电负荷气象数据列表
     * 
     * @param moduleWeatherData 光伏风电负荷气象数据
     * @return 光伏风电负荷气象数据
     */
    @Override
    public List<ModuleWeatherData> selectModuleWeatherDataList(ModuleWeatherData moduleWeatherData)
    {
        return moduleWeatherDataMapper.selectModuleWeatherDataList(moduleWeatherData);
    }

    /**
     * 新增光伏风电负荷气象数据
     * 
     * @param moduleWeatherData 光伏风电负荷气象数据
     * @return 结果
     */
    @Override
    public int insertModuleWeatherData(ModuleWeatherData moduleWeatherData)
    {
        return moduleWeatherDataMapper.insertModuleWeatherData(moduleWeatherData);
    }

    /**
     * 修改光伏风电负荷气象数据
     * 
     * @param moduleWeatherData 光伏风电负荷气象数据
     * @return 结果
     */
    @Override
    public int updateModuleWeatherData(ModuleWeatherData moduleWeatherData)
    {
        return moduleWeatherDataMapper.updateModuleWeatherData(moduleWeatherData);
    }

    /**
     * 批量删除光伏风电负荷气象数据
     * 
     * @param ids 需要删除的光伏风电负荷气象数据主键
     * @return 结果
     */
    @Override
    public int deleteModuleWeatherDataByIds(Long[] ids)
    {
        return moduleWeatherDataMapper.deleteModuleWeatherDataByIds(ids);
    }

    /**
     * 删除光伏风电负荷气象数据信息
     * 
     * @param id 光伏风电负荷气象数据主键
     * @return 结果
     */
    @Override
    public int deleteModuleWeatherDataById(Long id)
    {
        return moduleWeatherDataMapper.deleteModuleWeatherDataById(id);
    }
}
