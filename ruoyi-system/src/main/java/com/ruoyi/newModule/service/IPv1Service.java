package com.ruoyi.newModule.service;

import java.util.List;
import com.ruoyi.newModule.domain.Pv1;

/**
 * 数据Service接口
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public interface IPv1Service 
{
    /**
     * 查询数据
     * 
     * @param id 数据主键
     * @return 数据
     */
    public Pv1 selectPv1ById(Integer id);

    /**
     * 查询数据列表
     * 
     * @param pv1 数据
     * @return 数据集合
     */
    public List<Pv1> selectPv1List(Pv1 pv1);

    /**
     * 新增数据
     * 
     * @param pv1 数据
     * @return 结果
     */
    public int insertPv1(Pv1 pv1);

    /**
     * 修改数据
     * 
     * @param pv1 数据
     * @return 结果
     */
    public int updatePv1(Pv1 pv1);

    /**
     * 批量删除数据
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePv1ByIds(Integer[] ids);

    /**
     * 删除数据信息
     * 
     * @param id 数据主键
     * @return 结果
     */
    public int deletePv1ById(Integer id);
}
