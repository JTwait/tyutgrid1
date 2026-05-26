package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.ModulePvMapper;
import com.ruoyi.newModule.domain.ModulePv;
import com.ruoyi.newModule.service.IModulePvService;

/**
 * 光伏功率历史数据Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-24
 */
@Service
public class ModulePvServiceImpl implements IModulePvService 
{
    @Autowired
    private ModulePvMapper modulePvMapper;

    /**
     * 查询光伏功率历史数据
     * 
     * @param id 光伏功率历史数据主键
     * @return 光伏功率历史数据
     */
    @Override
    public ModulePv selectModulePvById(Integer id)
    {
        return modulePvMapper.selectModulePvById(id);
    }

    /**
     * 查询光伏功率历史数据列表
     * 
     * @param modulePv 光伏功率历史数据
     * @return 光伏功率历史数据
     */
    @Override
    public List<ModulePv> selectModulePvList(ModulePv modulePv)
    {
        return modulePvMapper.selectModulePvList(modulePv);
    }

    /**
     * 新增光伏功率历史数据
     * 
     * @param modulePv 光伏功率历史数据
     * @return 结果
     */
    @Override
    public int insertModulePv(ModulePv modulePv)
    {
        return modulePvMapper.insertModulePv(modulePv);
    }

    /**
     * 修改光伏功率历史数据
     * 
     * @param modulePv 光伏功率历史数据
     * @return 结果
     */
    @Override
    public int updateModulePv(ModulePv modulePv)
    {
        return modulePvMapper.updateModulePv(modulePv);
    }

    /**
     * 批量删除光伏功率历史数据
     * 
     * @param ids 需要删除的光伏功率历史数据主键
     * @return 结果
     */
    @Override
    public int deleteModulePvByIds(Integer[] ids)
    {
        return modulePvMapper.deleteModulePvByIds(ids);
    }

    /**
     * 删除光伏功率历史数据信息
     * 
     * @param id 光伏功率历史数据主键
     * @return 结果
     */
    @Override
    public int deleteModulePvById(Integer id)
    {
        return modulePvMapper.deleteModulePvById(id);
    }
}
