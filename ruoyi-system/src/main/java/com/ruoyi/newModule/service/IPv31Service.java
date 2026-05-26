package com.ruoyi.newModule.service;

import java.util.List;
import com.ruoyi.newModule.domain.Pv31;

/**
 * 数据Service接口
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public interface IPv31Service 
{
    /**
     * 查询数据
     * 
     * @param id 数据主键
     * @return 数据
     */
    public Pv31 selectPv31ById(Integer id);

    /**
     * 查询数据列表
     * 
     * @param pv31 数据
     * @return 数据集合
     */
    public List<Pv31> selectPv31List(Pv31 pv31);

    /**
     * 新增数据
     * 
     * @param pv31 数据
     * @return 结果
     */
    public int insertPv31(Pv31 pv31);

    /**
     * 修改数据
     * 
     * @param pv31 数据
     * @return 结果
     */
    public int updatePv31(Pv31 pv31);

    /**
     * 批量删除数据
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePv31ByIds(Integer[] ids);

    /**
     * 删除数据信息
     * 
     * @param id 数据主键
     * @return 结果
     */
    public int deletePv31ById(Integer id);
}
