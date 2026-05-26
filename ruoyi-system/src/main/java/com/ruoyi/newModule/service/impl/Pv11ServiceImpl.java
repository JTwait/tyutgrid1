package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.Pv11Mapper;
import com.ruoyi.newModule.domain.Pv11;
import com.ruoyi.newModule.service.IPv11Service;

/**
 * 数据Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
@Service
public class Pv11ServiceImpl implements IPv11Service 
{
    @Autowired
    private Pv11Mapper pv11Mapper;

    /**
     * 查询数据
     * 
     * @param id 数据主键
     * @return 数据
     */
    @Override
    public Pv11 selectPv11ById(Integer id)
    {
        return pv11Mapper.selectPv11ById(id);
    }

    /**
     * 查询数据列表
     * 
     * @param pv11 数据
     * @return 数据
     */
    @Override
    public List<Pv11> selectPv11List(Pv11 pv11)
    {
        return pv11Mapper.selectPv11List(pv11);
    }

    /**
     * 新增数据
     * 
     * @param pv11 数据
     * @return 结果
     */
    @Override
    public int insertPv11(Pv11 pv11)
    {
        return pv11Mapper.insertPv11(pv11);
    }

    /**
     * 修改数据
     * 
     * @param pv11 数据
     * @return 结果
     */
    @Override
    public int updatePv11(Pv11 pv11)
    {
        return pv11Mapper.updatePv11(pv11);
    }

    /**
     * 批量删除数据
     * 
     * @param ids 需要删除的数据主键
     * @return 结果
     */
    @Override
    public int deletePv11ByIds(Integer[] ids)
    {
        return pv11Mapper.deletePv11ByIds(ids);
    }

    /**
     * 删除数据信息
     * 
     * @param id 数据主键
     * @return 结果
     */
    @Override
    public int deletePv11ById(Integer id)
    {
        return pv11Mapper.deletePv11ById(id);
    }
}
