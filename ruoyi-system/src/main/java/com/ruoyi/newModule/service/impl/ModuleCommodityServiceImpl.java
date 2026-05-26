package com.ruoyi.newModule.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.ModuleCommodityMapper;
import com.ruoyi.newModule.domain.ModuleCommodity;
import com.ruoyi.newModule.service.IModuleCommodityService;

/**
 * 能源信息表Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-10-17
 */
@Service
public class ModuleCommodityServiceImpl implements IModuleCommodityService 
{
    @Autowired
    private ModuleCommodityMapper moduleCommodityMapper;

    /**
     * 查询能源信息表
     * 
     * @param id 能源信息表主键
     * @return 能源信息表
     */
    @Override
    public ModuleCommodity selectModuleCommodityById(Long id)
    {
        return moduleCommodityMapper.selectModuleCommodityById(id);
    }

    /**
     * 查询能源信息表列表
     * 
     * @param moduleCommodity 能源信息表
     * @return 能源信息表
     */
    @Override
    public List<ModuleCommodity> selectModuleCommodityList(ModuleCommodity moduleCommodity)
    {
        return moduleCommodityMapper.selectModuleCommodityList(moduleCommodity);
    }

    /**
     * 新增能源信息表
     * 
     * @param moduleCommodity 能源信息表
     * @return 结果
     */
    @Override
    public int insertModuleCommodity(ModuleCommodity moduleCommodity)
    {
        moduleCommodity.setCreateTime(DateUtils.getNowDate());
        return moduleCommodityMapper.insertModuleCommodity(moduleCommodity);
    }

    /**
     * 修改能源信息表
     * 
     * @param moduleCommodity 能源信息表
     * @return 结果
     */
    @Override
    public int updateModuleCommodity(ModuleCommodity moduleCommodity)
    {
        return moduleCommodityMapper.updateModuleCommodity(moduleCommodity);
    }

    /**
     * 批量删除能源信息表
     * 
     * @param ids 需要删除的能源信息表主键
     * @return 结果
     */
    @Override
    public int deleteModuleCommodityByIds(Long[] ids)
    {
        return moduleCommodityMapper.deleteModuleCommodityByIds(ids);
    }

    /**
     * 删除能源信息表信息
     * 
     * @param id 能源信息表主键
     * @return 结果
     */
    @Override
    public int deleteModuleCommodityById(Long id)
    {
        return moduleCommodityMapper.deleteModuleCommodityById(id);
    }

    @Override
    public ModuleCommodity selectModuleCommodityByUserName(String username) {
        return moduleCommodityMapper.selectModuleCommodityByUserName(username);
    }
}
