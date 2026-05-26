package com.ruoyi.newModule.service;

import java.util.List;
import com.ruoyi.newModule.domain.Pv11;

/**
 * 数据Service接口
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public interface IPv11Service 
{
    /**
     * 查询数据
     * 
     * @param id 数据主键
     * @return 数据
     */
    public Pv11 selectPv11ById(Integer id);

    /**
     * 查询数据列表
     * 
     * @param pv11 数据
     * @return 数据集合
     */
    public List<Pv11> selectPv11List(Pv11 pv11);

    /**
     * 新增数据
     * 
     * @param pv11 数据
     * @return 结果
     */
    public int insertPv11(Pv11 pv11);

    /**
     * 修改数据
     * 
     * @param pv11 数据
     * @return 结果
     */
    public int updatePv11(Pv11 pv11);

    /**
     * 批量删除数据
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePv11ByIds(Integer[] ids);

    /**
     * 删除数据信息
     * 
     * @param id 数据主键
     * @return 结果
     */
    public int deletePv11ById(Integer id);
}
