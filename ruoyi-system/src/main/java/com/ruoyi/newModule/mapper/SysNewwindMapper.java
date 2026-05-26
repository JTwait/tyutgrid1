package com.ruoyi.newModule.mapper;

import java.util.List;
import com.ruoyi.newModule.domain.SysNewwind;

/**
 * 区间预测Mapper接口
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public interface SysNewwindMapper 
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
     * 删除区间预测
     * 
     * @param id 区间预测主键
     * @return 结果
     */
    public int deleteSysNewwindById(Integer id);

    /**
     * 批量删除区间预测
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysNewwindByIds(Integer[] ids);
}
