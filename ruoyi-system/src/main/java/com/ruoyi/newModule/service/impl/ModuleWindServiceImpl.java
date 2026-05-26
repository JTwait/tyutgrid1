package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.ModuleWindMapper;
import com.ruoyi.newModule.domain.ModuleWind;
import com.ruoyi.newModule.service.IModuleWindService;

/**
 * 风电历史数据Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-24
 */
@Service
public class ModuleWindServiceImpl implements IModuleWindService 
{
    @Autowired
    private ModuleWindMapper moduleWindMapper;

    /**
     * 查询风电历史数据
     * 
     * @param id 风电历史数据主键
     * @return 风电历史数据
     */
    @Override
    public ModuleWind selectModuleWindById(Integer id)
    {
        return moduleWindMapper.selectModuleWindById(id);
    }

    /**
     * 查询风电历史数据列表
     * 
     * @param moduleWind 风电历史数据
     * @return 风电历史数据
     */
    @Override
    public List<ModuleWind> selectModuleWindList(ModuleWind moduleWind)
    {
        return moduleWindMapper.selectModuleWindList(moduleWind);
    }

    /**
     * 新增风电历史数据
     * 
     * @param moduleWind 风电历史数据
     * @return 结果
     */
    @Override
    public int insertModuleWind(ModuleWind moduleWind)
    {
        return moduleWindMapper.insertModuleWind(moduleWind);
    }

    /**
     * 修改风电历史数据
     * 
     * @param moduleWind 风电历史数据
     * @return 结果
     */
    @Override
    public int updateModuleWind(ModuleWind moduleWind)
    {
        return moduleWindMapper.updateModuleWind(moduleWind);
    }

    /**
     * 批量删除风电历史数据
     * 
     * @param ids 需要删除的风电历史数据主键
     * @return 结果
     */
    @Override
    public int deleteModuleWindByIds(Integer[] ids)
    {
        return moduleWindMapper.deleteModuleWindByIds(ids);
    }

    /**
     * 删除风电历史数据信息
     * 
     * @param id 风电历史数据主键
     * @return 结果
     */
    @Override
    public int deleteModuleWindById(Integer id)
    {
        return moduleWindMapper.deleteModuleWindById(id);
    }
}
