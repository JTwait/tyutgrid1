package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.Pv31Mapper;
import com.ruoyi.newModule.domain.Pv31;
import com.ruoyi.newModule.service.IPv31Service;

/**
 * 数据Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
@Service
public class Pv31ServiceImpl implements IPv31Service 
{
    @Autowired
    private Pv31Mapper pv31Mapper;

    /**
     * 查询数据
     * 
     * @param id 数据主键
     * @return 数据
     */
    @Override
    public Pv31 selectPv31ById(Integer id)
    {
        return pv31Mapper.selectPv31ById(id);
    }

    /**
     * 查询数据列表
     * 
     * @param pv31 数据
     * @return 数据
     */
    @Override
    public List<Pv31> selectPv31List(Pv31 pv31)
    {
        return pv31Mapper.selectPv31List(pv31);
    }

    /**
     * 新增数据
     * 
     * @param pv31 数据
     * @return 结果
     */
    @Override
    public int insertPv31(Pv31 pv31)
    {
        return pv31Mapper.insertPv31(pv31);
    }

    /**
     * 修改数据
     * 
     * @param pv31 数据
     * @return 结果
     */
    @Override
    public int updatePv31(Pv31 pv31)
    {
        return pv31Mapper.updatePv31(pv31);
    }

    /**
     * 批量删除数据
     * 
     * @param ids 需要删除的数据主键
     * @return 结果
     */
    @Override
    public int deletePv31ByIds(Integer[] ids)
    {
        return pv31Mapper.deletePv31ByIds(ids);
    }

    /**
     * 删除数据信息
     * 
     * @param id 数据主键
     * @return 结果
     */
    @Override
    public int deletePv31ById(Integer id)
    {
        return pv31Mapper.deletePv31ById(id);
    }
}
