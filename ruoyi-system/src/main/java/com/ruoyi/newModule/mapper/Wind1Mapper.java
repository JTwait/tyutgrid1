package com.ruoyi.newModule.mapper;

import java.util.List;
import com.ruoyi.newModule.domain.Wind1;

/**
 * 数据Mapper接口
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public interface Wind1Mapper 
{
    /**
     * 查询数据
     * 
     * @param id 数据主键
     * @return 数据
     */
    public Wind1 selectWind1ById(Integer id);

    /**
     * 查询数据列表
     * 
     * @param wind1 数据
     * @return 数据集合
     */
    public List<Wind1> selectWind1List(Wind1 wind1);

    /**
     * 新增数据
     * 
     * @param wind1 数据
     * @return 结果
     */
    public int insertWind1(Wind1 wind1);

    /**
     * 修改数据
     * 
     * @param wind1 数据
     * @return 结果
     */
    public int updateWind1(Wind1 wind1);

    /**
     * 删除数据
     * 
     * @param id 数据主键
     * @return 结果
     */
    public int deleteWind1ById(Integer id);

    /**
     * 批量删除数据
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWind1ByIds(Integer[] ids);
}
