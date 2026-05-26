package com.ruoyi.newModule.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.newModule.mapper.SysReli1Mapper;
import com.ruoyi.newModule.domain.SysReli1;
import com.ruoyi.newModule.service.ISysReli1Service;

/**
 * 热力Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
@Service
public class SysReli1ServiceImpl implements ISysReli1Service 
{
    @Autowired
    private SysReli1Mapper sysReli1Mapper;

    /**
     * 查询热力
     * 
     * @param activeEnergyDeliveredReceived 热力主键
     * @return 热力
     */
    @Override
    public SysReli1 selectSysReli1ByActiveEnergyDeliveredReceived(String activeEnergyDeliveredReceived)
    {
        return sysReli1Mapper.selectSysReli1ByActiveEnergyDeliveredReceived(activeEnergyDeliveredReceived);
    }

    /**
     * 查询热力列表
     * 
     * @param sysReli1 热力
     * @return 热力
     */
    @Override
    public List<SysReli1> selectSysReli1List(SysReli1 sysReli1)
    {
        return sysReli1Mapper.selectSysReli1List(sysReli1);
    }

    /**
     * 新增热力
     * 
     * @param sysReli1 热力
     * @return 结果
     */
    @Override
    public int insertSysReli1(SysReli1 sysReli1)
    {
        return sysReli1Mapper.insertSysReli1(sysReli1);
    }

    /**
     * 修改热力
     * 
     * @param sysReli1 热力
     * @return 结果
     */
    @Override
    public int updateSysReli1(SysReli1 sysReli1)
    {
        return sysReli1Mapper.updateSysReli1(sysReli1);
    }

    /**
     * 批量删除热力
     * 
     * @param activeEnergyDeliveredReceiveds 需要删除的热力主键
     * @return 结果
     */
    @Override
    public int deleteSysReli1ByActiveEnergyDeliveredReceiveds(String[] activeEnergyDeliveredReceiveds)
    {
        return sysReli1Mapper.deleteSysReli1ByActiveEnergyDeliveredReceiveds(activeEnergyDeliveredReceiveds);
    }

    /**
     * 删除热力信息
     * 
     * @param activeEnergyDeliveredReceived 热力主键
     * @return 结果
     */
    @Override
    public int deleteSysReli1ByActiveEnergyDeliveredReceived(String activeEnergyDeliveredReceived)
    {
        return sysReli1Mapper.deleteSysReli1ByActiveEnergyDeliveredReceived(activeEnergyDeliveredReceived);
    }
}
