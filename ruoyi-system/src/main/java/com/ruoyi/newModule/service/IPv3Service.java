package com.ruoyi.newModule.service;

import java.util.List;
import com.ruoyi.newModule.domain.Pv3;

/**
 * 数据Service接口
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public interface IPv3Service 
{
    /**
     * 查询数据
     * 
     * @param id 数据主键
     * @return 数据
     */
    public Pv3 selectPv3ById(Integer id);

    /**
     * 查询数据列表
     * 
     * @param pv3 数据
     * @return 数据集合
     */
    public List<Pv3> selectPv3List(Pv3 pv3);

    /**
     * 新增数据
     * 
     * @param pv3 数据
     * @return 结果
     */
    public int insertPv3(Pv3 pv3);

    /**
     * 修改数据
     * 
     * @param pv3 数据
     * @return 结果
     */
    public int updatePv3(Pv3 pv3);

    /**
     * 批量删除数据
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePv3ByIds(Integer[] ids);

    /**
     * 删除数据信息
     * 
     * @param id 数据主键
     * @return 结果
     */
    public int deletePv3ById(Integer id);
}
