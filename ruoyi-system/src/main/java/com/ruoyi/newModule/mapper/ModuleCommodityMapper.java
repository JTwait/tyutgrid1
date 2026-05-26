package com.ruoyi.newModule.mapper;

import java.util.List;
import com.ruoyi.newModule.domain.ModuleCommodity;

/**
 * 能源信息表Mapper接口
 * 
 * @author ruoyi
 * @date 2024-10-17
 */
public interface ModuleCommodityMapper 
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
     * 删除能源信息表
     * 
     * @param id 能源信息表主键
     * @return 结果
     */
    public int deleteModuleCommodityById(Long id);

    /**
     * 批量删除能源信息表
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteModuleCommodityByIds(Long[] ids);

    ModuleCommodity selectModuleCommodityByUserName(String username);
}
