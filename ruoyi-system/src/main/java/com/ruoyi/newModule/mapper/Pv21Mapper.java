package com.ruoyi.newModule.mapper;

import java.util.List;
import com.ruoyi.newModule.domain.Pv21;

/**
 * 数据Mapper接口
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public interface Pv21Mapper 
{
    /**
     * 查询数据
     * 
     * @param id 数据主键
     * @return 数据
     */
    public Pv21 selectPv21ById(Integer id);

    /**
     * 查询数据列表
     * 
     * @param pv21 数据
     * @return 数据集合
     */
    public List<Pv21> selectPv21List(Pv21 pv21);

    /**
     * 新增数据
     * 
     * @param pv21 数据
     * @return 结果
     */
    public int insertPv21(Pv21 pv21);

    /**
     * 修改数据
     * 
     * @param pv21 数据
     * @return 结果
     */
    public int updatePv21(Pv21 pv21);

    /**
     * 删除数据
     * 
     * @param id 数据主键
     * @return 结果
     */
    public int deletePv21ById(Integer id);

    /**
     * 批量删除数据
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePv21ByIds(Integer[] ids);
}
