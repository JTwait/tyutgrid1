package com.ruoyi.newModule.service;

import java.util.List;
import com.ruoyi.newModule.domain.SysNewwind;

/**
 * 区间预测Service接口
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public interface ISysNewwindService 
{
    /**
     * 查询区间预测
     * 
     * @param id 区间预测主键
     * @return 区间预测
     */
    public SysNewwind selectSysNewwindById(Integer id);

    /**
     * 查询区间预测列表
     * 
     * @param sysNewwind 区间预测
     * @return 区间预测集合
     */
    public List<SysNewwind> selectSysNewwindList(SysNewwind sysNewwind);

    /**
     * 新增区间预测
     * 
     * @param sysNewwind 区间预测
     * @return 结果
     */
    public int insertSysNewwind(SysNewwind sysNewwind);

    /**
     * 修改区间预测
     * 
     * @param sysNewwind 区间预测
     * @return 结果
     */
    public int updateSysNewwind(SysNewwind sysNewwind);

    /**
     * 批量删除区间预测
     * 
     * @param ids 需要删除的区间预测主键集合
     * @return 结果
     */
    public int deleteSysNewwindByIds(Integer[] ids);

    /**
     * 删除区间预测信息
     * 
     * @param id 区间预测主键
     * @return 结果
     */
    public int deleteSysNewwindById(Integer id);
}
