package com.ruoyi.newModule.service;

import java.util.List;
import com.ruoyi.newModule.domain.Wind2;

/**
 * 数据Service接口
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public interface IWind2Service 
{
    /**
     * 查询数据
     * 
     * @param id 数据主键
     * @return 数据
     */
    public Wind2 selectWind2ById(Integer id);

    /**
     * 查询数据列表
     * 
     * @param wind2 数据
     * @return 数据集合
     */
    public List<Wind2> selectWind2List(Wind2 wind2);

    /**
     * 新增数据
     * 
     * @param wind2 数据
     * @return 结果
     */
    public int insertWind2(Wind2 wind2);

    /**
     * 修改数据
     * 
     * @param wind2 数据
     * @return 结果
     */
    public int updateWind2(Wind2 wind2);

    /**
     * 批量删除数据
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWind2ByIds(Integer[] ids);

    /**
     * 删除数据信息
     * 
     * @param id 数据主键
     * @return 结果
     */
    public int deleteWind2ById(Integer id);
}
