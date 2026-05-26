package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.Pv3Mapper;
import com.ruoyi.newModule.domain.Pv3;
import com.ruoyi.newModule.service.IPv3Service;

/**
 * 数据Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
@Service
public class Pv3ServiceImpl implements IPv3Service 
{
    @Autowired
    private Pv3Mapper pv3Mapper;

    /**
     * 查询数据
     * 
     * @param id 数据主键
     * @return 数据
     */
    @Override
    public Pv3 selectPv3ById(Integer id)
    {
        return pv3Mapper.selectPv3ById(id);
    }

    /**
     * 查询数据列表
     * 
     * @param pv3 数据
     * @return 数据
     */
    @Override
    public List<Pv3> selectPv3List(Pv3 pv3)
    {
        return pv3Mapper.selectPv3List(pv3);
    }

    /**
     * 新增数据
     * 
     * @param pv3 数据
     * @return 结果
     */
    @Override
    public int insertPv3(Pv3 pv3)
    {
        return pv3Mapper.insertPv3(pv3);
    }

    /**
     * 修改数据
     * 
     * @param pv3 数据
     * @return 结果
     */
    @Override
    public int updatePv3(Pv3 pv3)
    {
        return pv3Mapper.updatePv3(pv3);
    }

    /**
     * 批量删除数据
     * 
     * @param ids 需要删除的数据主键
     * @return 结果
     */
    @Override
    public int deletePv3ByIds(Integer[] ids)
    {
        return pv3Mapper.deletePv3ByIds(ids);
    }

    /**
     * 删除数据信息
     * 
     * @param id 数据主键
     * @return 结果
     */
    @Override
    public int deletePv3ById(Integer id)
    {
        return pv3Mapper.deletePv3ById(id);
    }
}
