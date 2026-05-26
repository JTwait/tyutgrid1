package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.Pv2Mapper;
import com.ruoyi.newModule.domain.Pv2;
import com.ruoyi.newModule.service.IPv2Service;

/**
 * 数据Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
@Service
public class Pv2ServiceImpl implements IPv2Service 
{
    @Autowired
    private Pv2Mapper pv2Mapper;

    /**
     * 查询数据
     * 
     * @param id 数据主键
     * @return 数据
     */
    @Override
    public Pv2 selectPv2ById(Integer id)
    {
        return pv2Mapper.selectPv2ById(id);
    }

    /**
     * 查询数据列表
     * 
     * @param pv2 数据
     * @return 数据
     */
    @Override
    public List<Pv2> selectPv2List(Pv2 pv2)
    {
        return pv2Mapper.selectPv2List(pv2);
    }

    /**
     * 新增数据
     * 
     * @param pv2 数据
     * @return 结果
     */
    @Override
    public int insertPv2(Pv2 pv2)
    {
        return pv2Mapper.insertPv2(pv2);
    }

    /**
     * 修改数据
     * 
     * @param pv2 数据
     * @return 结果
     */
    @Override
    public int updatePv2(Pv2 pv2)
    {
        return pv2Mapper.updatePv2(pv2);
    }

    /**
     * 批量删除数据
     * 
     * @param ids 需要删除的数据主键
     * @return 结果
     */
    @Override
    public int deletePv2ByIds(Integer[] ids)
    {
        return pv2Mapper.deletePv2ByIds(ids);
    }

    /**
     * 删除数据信息
     * 
     * @param id 数据主键
     * @return 结果
     */
    @Override
    public int deletePv2ById(Integer id)
    {
        return pv2Mapper.deletePv2ById(id);
    }
}
