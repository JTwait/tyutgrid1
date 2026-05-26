package com.ruoyi.newModule.service;

import java.util.List;
import com.ruoyi.newModule.domain.ModuleOrder;

/**
 * 订单表Service接口
 * 
 * @author ruoyi
 * @date 2024-10-16
 */
public interface IModuleOrderService 
{
    /**
     * 查询订单表
     * 
     * @param id 订单表主键
     * @return 订单表
     */
    public ModuleOrder selectModuleOrderById(Long id);

    /**
     * 查询订单表列表
     * 
     * @param moduleOrder 订单表
     * @return 订单表集合
     */
    public List<ModuleOrder> selectModuleOrderList(ModuleOrder moduleOrder);

    /**
     * 新增订单表
     * 
     * @param moduleOrder 订单表
     * @return 结果
     */
    public int insertModuleOrder(ModuleOrder moduleOrder);

    /**
     * 修改订单表
     * 
     * @param moduleOrder 订单表
     * @return 结果
     */
    public int updateModuleOrder(ModuleOrder moduleOrder);

    /**
     * 批量删除订单表
     * 
     * @param ids 需要删除的订单表主键集合
     * @return 结果
     */
    public int deleteModuleOrderByIds(Long[] ids);

    /**
     * 删除订单表信息
     * 
     * @param id 订单表主键
     * @return 结果
     */
    public int deleteModuleOrderById(Long id);
}
