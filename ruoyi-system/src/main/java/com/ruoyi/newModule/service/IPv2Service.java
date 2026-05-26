package com.ruoyi.newModule.service;

import java.util.List;
import com.ruoyi.newModule.domain.Pv2;

/**
 * 数据Service接口
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public interface IPv2Service 
{
    /**
     * 查询数据
     * 
     * @param id 数据主键
     * @return 数据
     */
    public Pv2 selectPv2ById(Integer id);

    /**
     * 查询数据列表
     * 
     * @param pv2 数据
     * @return 数据集合
     */
    public List<Pv2> selectPv2List(Pv2 pv2);

    /**
     * 新增数据
     * 
     * @param pv2 数据
     * @return 结果
     */
    public int insertPv2(Pv2 pv2);

    /**
     * 修改数据
     * 
     * @param pv2 数据
     * @return 结果
     */
    public int updatePv2(Pv2 pv2);

    /**
     * 批量删除数据
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePv2ByIds(Integer[] ids);

    /**
     * 删除数据信息
     * 
     * @param id 数据主键
     * @return 结果
     */
    public int deletePv2ById(Integer id);
}
