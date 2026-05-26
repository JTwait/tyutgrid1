package com.ruoyi.newModule.service;

import java.util.List;
import com.ruoyi.newModule.domain.ModulePv;

/**
 * 光伏功率历史数据Service接口
 * 
 * @author ruoyi
 * @date 2024-09-24
 */
public interface IModulePvService 
{
    /**
     * 查询光伏功率历史数据
     * 
     * @param id 光伏功率历史数据主键
     * @return 光伏功率历史数据
     */
    public ModulePv selectModulePvById(Integer id);

    /**
     * 查询光伏功率历史数据列表
     * 
     * @param modulePv 光伏功率历史数据
     * @return 光伏功率历史数据集合
     */
    public List<ModulePv> selectModulePvList(ModulePv modulePv);

    /**
     * 新增光伏功率历史数据
     * 
     * @param modulePv 光伏功率历史数据
     * @return 结果
     */
    public int insertModulePv(ModulePv modulePv);

    /**
     * 修改光伏功率历史数据
     * 
     * @param modulePv 光伏功率历史数据
     * @return 结果
     */
    public int updateModulePv(ModulePv modulePv);

    /**
     * 批量删除光伏功率历史数据
     * 
     * @param ids 需要删除的光伏功率历史数据主键集合
     * @return 结果
     */
    public int deleteModulePvByIds(Integer[] ids);

    /**
     * 删除光伏功率历史数据信息
     * 
     * @param id 光伏功率历史数据主键
     * @return 结果
     */
    public int deleteModulePvById(Integer id);
}
