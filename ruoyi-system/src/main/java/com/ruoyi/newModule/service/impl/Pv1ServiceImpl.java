package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.Pv1Mapper;
import com.ruoyi.newModule.domain.Pv1;
import com.ruoyi.newModule.service.IPv1Service;

/**
 * 数据Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
@Service
public class Pv1ServiceImpl implements IPv1Service 
{
    @Autowired
    private Pv1Mapper pv1Mapper;

    /**
     * 查询数据
     * 
     * @param id 数据主键
     * @return 数据
     */
    @Override
    public Pv1 selectPv1ById(Integer id)
    {
        return pv1Mapper.selectPv1ById(id);
    }

    /**
     * 查询数据列表
     * 
     * @param pv1 数据
     * @return 数据
     */
    @Override
    public List<Pv1> selectPv1List(Pv1 pv1)
    {
        return pv1Mapper.selectPv1List(pv1);
    }

    /**
     * 新增数据
     * 
     * @param pv1 数据
     * @return 结果
     */
    @Override
    public int insertPv1(Pv1 pv1)
    {
        return pv1Mapper.insertPv1(pv1);
    }

    /**
     * 修改数据
     * 
     * @param pv1 数据
     * @return 结果
     */
    @Override
    public int updatePv1(Pv1 pv1)
    {
        return pv1Mapper.updatePv1(pv1);
    }

    /**
     * 批量删除数据
     * 
     * @param ids 需要删除的数据主键
     * @return 结果
     */
    @Override
    public int deletePv1ByIds(Integer[] ids)
    {
        return pv1Mapper.deletePv1ByIds(ids);
    }

    /**
     * 删除数据信息
     * 
     * @param id 数据主键
     * @return 结果
     */
    @Override
    public int deletePv1ById(Integer id)
    {
        return pv1Mapper.deletePv1ById(id);
    }
}
