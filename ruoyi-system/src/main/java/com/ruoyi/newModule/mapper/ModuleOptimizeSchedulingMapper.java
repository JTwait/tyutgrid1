package com.ruoyi.newModule.mapper;

import java.util.List;
import com.ruoyi.newModule.domain.ModuleOptimizeScheduling;

/**
 * 优化调度数据Mapper接口
 * 
 * @author ruoyi
 * @date 2024-09-26
 */
public interface ModuleOptimizeSchedulingMapper 
{
    /**
     * 查询优化调度数据
     * 
     * @param id 优化调度数据主键
     * @return 优化调度数据
     */
    public ModuleOptimizeScheduling selectModuleOptimizeSchedulingById(Integer id);

    /**
     * 查询优化调度数据列表
     * 
     * @param moduleOptimizeScheduling 优化调度数据
     * @return 优化调度数据集合
     */
    public List<ModuleOptimizeScheduling> selectModuleOptimizeSchedulingList(ModuleOptimizeScheduling moduleOptimizeScheduling);

    /**
     * 新增优化调度数据
     * 
     * @param moduleOptimizeScheduling 优化调度数据
     * @return 结果
     */
    public int insertModuleOptimizeScheduling(ModuleOptimizeScheduling moduleOptimizeScheduling);

    /**
     * 修改优化调度数据
     * 
     * @param moduleOptimizeScheduling 优化调度数据
     * @return 结果
     */
    public int updateModuleOptimizeScheduling(ModuleOptimizeScheduling moduleOptimizeScheduling);

    /**
     * 删除优化调度数据
     * 
     * @param id 优化调度数据主键
     * @return 结果
     */
    public int deleteModuleOptimizeSchedulingById(Integer id);

    /**
     * 批量删除优化调度数据
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteModuleOptimizeSchedulingByIds(Integer[] ids);
}
