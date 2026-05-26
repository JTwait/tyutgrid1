package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.ModuleOptimizeSchedulingMapper;
import com.ruoyi.newModule.domain.ModuleOptimizeScheduling;
import com.ruoyi.newModule.service.IModuleOptimizeSchedulingService;

/**
 * 优化调度数据Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-26
 */
@Service
public class ModuleOptimizeSchedulingServiceImpl implements IModuleOptimizeSchedulingService 
{
    @Autowired
    private ModuleOptimizeSchedulingMapper moduleOptimizeSchedulingMapper;

    /**
     * 查询优化调度数据
     * 
     * @param id 优化调度数据主键
     * @return 优化调度数据
     */
    @Override
    public ModuleOptimizeScheduling selectModuleOptimizeSchedulingById(Integer id)
    {
        return moduleOptimizeSchedulingMapper.selectModuleOptimizeSchedulingById(id);
    }

    /**
     * 查询优化调度数据列表
     * 
     * @param moduleOptimizeScheduling 优化调度数据
     * @return 优化调度数据
     */
    @Override
    public List<ModuleOptimizeScheduling> selectModuleOptimizeSchedulingList(ModuleOptimizeScheduling moduleOptimizeScheduling)
    {
        return moduleOptimizeSchedulingMapper.selectModuleOptimizeSchedulingList(moduleOptimizeScheduling);
    }

    /**
     * 新增优化调度数据
     * 
     * @param moduleOptimizeScheduling 优化调度数据
     * @return 结果
     */
    @Override
    public int insertModuleOptimizeScheduling(ModuleOptimizeScheduling moduleOptimizeScheduling)
    {
        return moduleOptimizeSchedulingMapper.insertModuleOptimizeScheduling(moduleOptimizeScheduling);
    }

    /**
     * 修改优化调度数据
     * 
     * @param moduleOptimizeScheduling 优化调度数据
     * @return 结果
     */
    @Override
    public int updateModuleOptimizeScheduling(ModuleOptimizeScheduling moduleOptimizeScheduling)
    {
        return moduleOptimizeSchedulingMapper.updateModuleOptimizeScheduling(moduleOptimizeScheduling);
    }

    /**
     * 批量删除优化调度数据
     * 
     * @param ids 需要删除的优化调度数据主键
     * @return 结果
     */
    @Override
    public int deleteModuleOptimizeSchedulingByIds(Integer[] ids)
    {
        return moduleOptimizeSchedulingMapper.deleteModuleOptimizeSchedulingByIds(ids);
    }

    /**
     * 删除优化调度数据信息
     * 
     * @param id 优化调度数据主键
     * @return 结果
     */
    @Override
    public int deleteModuleOptimizeSchedulingById(Integer id)
    {
        return moduleOptimizeSchedulingMapper.deleteModuleOptimizeSchedulingById(id);
    }
}
