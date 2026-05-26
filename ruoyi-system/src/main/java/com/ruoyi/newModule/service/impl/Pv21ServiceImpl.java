package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.Pv21Mapper;
import com.ruoyi.newModule.domain.Pv21;
import com.ruoyi.newModule.service.IPv21Service;

/**
 * 数据Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
@Service
public class Pv21ServiceImpl implements IPv21Service 
{
    @Autowired
    private Pv21Mapper pv21Mapper;

    /**
     * 查询数据
     * 
     * @param id 数据主键
     * @return 数据
     */
    @Override
    public Pv21 selectPv21ById(Integer id)
    {
        return pv21Mapper.selectPv21ById(id);
    }

    /**
     * 查询数据列表
     * 
     * @param pv21 数据
     * @return 数据
     */
    @Override
    public List<Pv21> selectPv21List(Pv21 pv21)
    {
        return pv21Mapper.selectPv21List(pv21);
    }

    /**
     * 新增数据
     * 
     * @param pv21 数据
     * @return 结果
     */
    @Override
    public int insertPv21(Pv21 pv21)
    {
        return pv21Mapper.insertPv21(pv21);
    }

    /**
     * 修改数据
     * 
     * @param pv21 数据
     * @return 结果
     */
    @Override
    public int updatePv21(Pv21 pv21)
    {
        return pv21Mapper.updatePv21(pv21);
    }

    /**
     * 批量删除数据
     * 
     * @param ids 需要删除的数据主键
     * @return 结果
     */
    @Override
    public int deletePv21ByIds(Integer[] ids)
    {
        return pv21Mapper.deletePv21ByIds(ids);
    }

    /**
     * 删除数据信息
     * 
     * @param id 数据主键
     * @return 结果
     */
    @Override
    public int deletePv21ById(Integer id)
    {
        return pv21Mapper.deletePv21ById(id);
    }
}
