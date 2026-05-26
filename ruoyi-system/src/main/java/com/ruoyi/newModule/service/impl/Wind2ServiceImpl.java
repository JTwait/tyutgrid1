package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.Wind2Mapper;
import com.ruoyi.newModule.domain.Wind2;
import com.ruoyi.newModule.service.IWind2Service;

/**
 * 数据Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
@Service
public class Wind2ServiceImpl implements IWind2Service 
{
    @Autowired
    private Wind2Mapper wind2Mapper;

    /**
     * 查询数据
     * 
     * @param id 数据主键
     * @return 数据
     */
    @Override
    public Wind2 selectWind2ById(Integer id)
    {
        return wind2Mapper.selectWind2ById(id);
    }

    /**
     * 查询数据列表
     * 
     * @param wind2 数据
     * @return 数据
     */
    @Override
    public List<Wind2> selectWind2List(Wind2 wind2)
    {
        return wind2Mapper.selectWind2List(wind2);
    }

    /**
     * 新增数据
     * 
     * @param wind2 数据
     * @return 结果
     */
    @Override
    public int insertWind2(Wind2 wind2)
    {
        return wind2Mapper.insertWind2(wind2);
    }

    /**
     * 修改数据
     * 
     * @param wind2 数据
     * @return 结果
     */
    @Override
    public int updateWind2(Wind2 wind2)
    {
        return wind2Mapper.updateWind2(wind2);
    }

    /**
     * 批量删除数据
     * 
     * @param ids 需要删除的数据主键
     * @return 结果
     */
    @Override
    public int deleteWind2ByIds(Integer[] ids)
    {
        return wind2Mapper.deleteWind2ByIds(ids);
    }

    /**
     * 删除数据信息
     * 
     * @param id 数据主键
     * @return 结果
     */
    @Override
    public int deleteWind2ById(Integer id)
    {
        return wind2Mapper.deleteWind2ById(id);
    }
}
