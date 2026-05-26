package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.SysNewwindMapper;
import com.ruoyi.newModule.domain.SysNewwind;
import com.ruoyi.newModule.service.ISysNewwindService;

/**
 * 区间预测Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
@Service
public class SysNewwindServiceImpl implements ISysNewwindService 
{
    @Autowired
    private SysNewwindMapper sysNewwindMapper;

    /**
     * 查询区间预测
     * 
     * @param id 区间预测主键
     * @return 区间预测
     */
    @Override
    public SysNewwind selectSysNewwindById(Integer id)
    {
        return sysNewwindMapper.selectSysNewwindById(id);
    }

    /**
     * 查询区间预测列表
     * 
     * @param sysNewwind 区间预测
     * @return 区间预测
     */
    @Override
    public List<SysNewwind> selectSysNewwindList(SysNewwind sysNewwind)
    {
        return sysNewwindMapper.selectSysNewwindList(sysNewwind);
    }

    /**
     * 新增区间预测
     * 
     * @param sysNewwind 区间预测
     * @return 结果
     */
    @Override
    public int insertSysNewwind(SysNewwind sysNewwind)
    {
        return sysNewwindMapper.insertSysNewwind(sysNewwind);
    }

    /**
     * 修改区间预测
     * 
     * @param sysNewwind 区间预测
     * @return 结果
     */
    @Override
    public int updateSysNewwind(SysNewwind sysNewwind)
    {
        return sysNewwindMapper.updateSysNewwind(sysNewwind);
    }

    /**
     * 批量删除区间预测
     * 
     * @param ids 需要删除的区间预测主键
     * @return 结果
     */
    @Override
    public int deleteSysNewwindByIds(Integer[] ids)
    {
        return sysNewwindMapper.deleteSysNewwindByIds(ids);
    }

    /**
     * 删除区间预测信息
     * 
     * @param id 区间预测主键
     * @return 结果
     */
    @Override
    public int deleteSysNewwindById(Integer id)
    {
        return sysNewwindMapper.deleteSysNewwindById(id);
    }
}
