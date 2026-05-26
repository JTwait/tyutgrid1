package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.ModuleOrderMapper;
import com.ruoyi.newModule.domain.ModuleOrder;
import com.ruoyi.newModule.service.IModuleOrderService;

/**
 * 订单表Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-10-16
 */
@Service
public class ModuleOrderServiceImpl implements IModuleOrderService 
{
    @Autowired
    private ModuleOrderMapper moduleOrderMapper;

    /**
     * 查询订单表
     * 
     * @param id 订单表主键
     * @return 订单表
     */
    @Override
    public ModuleOrder selectModuleOrderById(Long id)
    {
        return moduleOrderMapper.selectModuleOrderById(id);
    }

    /**
     * 查询订单表列表
     * 
     * @param moduleOrder 订单表
     * @return 订单表
     */
    @Override
    public List<ModuleOrder> selectModuleOrderList(ModuleOrder moduleOrder)
    {
        return moduleOrderMapper.selectModuleOrderList(moduleOrder);
    }

    /**
     * 新增订单表
     * 
     * @param moduleOrder 订单表
     * @return 结果
     */
    @Override
    public int insertModuleOrder(ModuleOrder moduleOrder)
    {
        return moduleOrderMapper.insertModuleOrder(moduleOrder);
    }

    /**
     * 修改订单表
     * 
     * @param moduleOrder 订单表
     * @return 结果
     */
    @Override
    public int updateModuleOrder(ModuleOrder moduleOrder)
    {
        return moduleOrderMapper.updateModuleOrder(moduleOrder);
    }

    /**
     * 批量删除订单表
     * 
     * @param ids 需要删除的订单表主键
     * @return 结果
     */
    @Override
    public int deleteModuleOrderByIds(Long[] ids)
    {
        return moduleOrderMapper.deleteModuleOrderByIds(ids);
    }

    /**
     * 删除订单表信息
     * 
     * @param id 订单表主键
     * @return 结果
     */
    @Override
    public int deleteModuleOrderById(Long id)
    {
        return moduleOrderMapper.deleteModuleOrderById(id);
    }
}
