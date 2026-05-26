package com.ruoyi.newModule.service;

import java.util.List;
import com.ruoyi.newModule.domain.ModuleLoad;

/**
 * 负荷数据Service接口
 * 
 * @author ruoyi
 * @date 2024-09-04
 */
public interface IModuleLoadService 
{
    /**
     * 查询负荷数据
     * 
     * @param id 负荷数据主键
     * @return 负荷数据
     */
    public ModuleLoad selectModuleLoadById(Integer id);

    /**
     * 查询负荷数据列表
     * 
     * @param moduleLoad 负荷数据
     * @return 负荷数据集合
     */
    public List<ModuleLoad> selectModuleLoadList(ModuleLoad moduleLoad);

    /**
     * 新增负荷数据
     * 
     * @param moduleLoad 负荷数据
     * @return 结果
     */
    public int insertModuleLoad(ModuleLoad moduleLoad);

    /**
     * 修改负荷数据
     * 
     * @param moduleLoad 负荷数据
     * @return 结果
     */
    public int updateModuleLoad(ModuleLoad moduleLoad);

    /**
     * 批量删除负荷数据
     * 
     * @param ids 需要删除的负荷数据主键集合
     * @return 结果
     */
    public int deleteModuleLoadByIds(Integer[] ids);

    /**
     * 删除负荷数据信息
     * 
     * @param id 负荷数据主键
     * @return 结果
     */
    public int deleteModuleLoadById(Integer id);
}
