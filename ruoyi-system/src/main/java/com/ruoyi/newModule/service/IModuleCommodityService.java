package com.ruoyi.newModule.service;

import java.util.List;
import com.ruoyi.newModule.domain.ModuleCommodity;

/**
 * 能源信息表Service接口
 * 
 * @author ruoyi
 * @date 2024-10-17
 */
public interface IModuleCommodityService 
{
    /**
     * 查询能源信息表
     * 
     * @param id 能源信息表主键
     * @return 能源信息表
     */
    public ModuleCommodity selectModuleCommodityById(Long id);

    /**
     * 查询能源信息表列表
     * 
     * @param moduleCommodity 能源信息表
     * @return 能源信息表集合
     */
    public List<ModuleCommodity> selectModuleCommodityList(ModuleCommodity moduleCommodity);

    /**
     * 新增能源信息表
     * 
     * @param moduleCommodity 能源信息表
     * @return 结果
     */
    public int insertModuleCommodity(ModuleCommodity moduleCommodity);

    /**
     * 修改能源信息表
     * 
     * @param moduleCommodity 能源信息表
     * @return 结果
     */
    public int updateModuleCommodity(ModuleCommodity moduleCommodity);

    /**
     * 批量删除能源信息表
     * 
     * @param ids 需要删除的能源信息表主键集合
     * @return 结果
     */
    public int deleteModuleCommodityByIds(Long[] ids);

    /**
     * 删除能源信息表信息
     * 
     * @param id 能源信息表主键
     * @return 结果
     */
    public int deleteModuleCommodityById(Long id);

    ModuleCommodity selectModuleCommodityByUserName(String username);
}
