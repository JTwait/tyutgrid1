package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.ModuleLoadMapper;
import com.ruoyi.newModule.domain.ModuleLoad;
import com.ruoyi.newModule.service.IModuleLoadService;

/**
 * 负荷数据Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-04
 */
@Service
public class ModuleLoadServiceImpl implements IModuleLoadService 
{
    @Autowired
    private ModuleLoadMapper moduleLoadMapper;

    /**
     * 查询负荷数据
     * 
     * @param id 负荷数据主键
     * @return 负荷数据
     */
    @Override
    public ModuleLoad selectModuleLoadById(Integer id)
    {
        return moduleLoadMapper.selectModuleLoadById(id);
    }

    /**
     * 查询负荷数据列表
     * 
     * @param moduleLoad 负荷数据
     * @return 负荷数据
     */
    @Override
    public List<ModuleLoad> selectModuleLoadList(ModuleLoad moduleLoad)
    {
        return moduleLoadMapper.selectModuleLoadList(moduleLoad);
    }

    /**
     * 新增负荷数据
     * 
     * @param moduleLoad 负荷数据
     * @return 结果
     */
    @Override
    public int insertModuleLoad(ModuleLoad moduleLoad)
    {
        return moduleLoadMapper.insertModuleLoad(moduleLoad);
    }

    /**
     * 修改负荷数据
     * 
     * @param moduleLoad 负荷数据
     * @return 结果
     */
    @Override
    public int updateModuleLoad(ModuleLoad moduleLoad)
    {
        return moduleLoadMapper.updateModuleLoad(moduleLoad);
    }

    /**
     * 批量删除负荷数据
     * 
     * @param ids 需要删除的负荷数据主键
     * @return 结果
     */
    @Override
    public int deleteModuleLoadByIds(Integer[] ids)
    {
        return moduleLoadMapper.deleteModuleLoadByIds(ids);
    }

    /**
     * 删除负荷数据信息
     * 
     * @param id 负荷数据主键
     * @return 结果
     */
    @Override
    public int deleteModuleLoadById(Integer id)
    {
        return moduleLoadMapper.deleteModuleLoadById(id);
    }
}
