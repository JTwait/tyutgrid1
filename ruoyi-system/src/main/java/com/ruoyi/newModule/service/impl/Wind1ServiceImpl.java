package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.Wind1Mapper;
import com.ruoyi.newModule.domain.Wind1;
import com.ruoyi.newModule.service.IWind1Service;

/**
 * 数据Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
@Service
public class Wind1ServiceImpl implements IWind1Service 
{
    @Autowired
    private Wind1Mapper wind1Mapper;

    /**
     * 查询数据
     * 
     * @param id 数据主键
     * @return 数据
     */
    @Override
    public Wind1 selectWind1ById(Integer id)
    {
        return wind1Mapper.selectWind1ById(id);
    }

    /**
     * 查询数据列表
     * 
     * @param wind1 数据
     * @return 数据
     */
    @Override
    public List<Wind1> selectWind1List(Wind1 wind1)
    {
        return wind1Mapper.selectWind1List(wind1);
    }

    /**
     * 新增数据
     * 
     * @param wind1 数据
     * @return 结果
     */
    @Override
    public int insertWind1(Wind1 wind1)
    {
        return wind1Mapper.insertWind1(wind1);
    }

    /**
     * 修改数据
     * 
     * @param wind1 数据
     * @return 结果
     */
    @Override
    public int updateWind1(Wind1 wind1)
    {
        return wind1Mapper.updateWind1(wind1);
    }

    /**
     * 批量删除数据
     * 
     * @param ids 需要删除的数据主键
     * @return 结果
     */
    @Override
    public int deleteWind1ByIds(Integer[] ids)
    {
        return wind1Mapper.deleteWind1ByIds(ids);
    }

    /**
     * 删除数据信息
     * 
     * @param id 数据主键
     * @return 结果
     */
    @Override
    public int deleteWind1ById(Integer id)
    {
        return wind1Mapper.deleteWind1ById(id);
    }
}
