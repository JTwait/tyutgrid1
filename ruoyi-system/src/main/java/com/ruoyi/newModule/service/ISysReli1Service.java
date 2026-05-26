package com.ruoyi.newModule.service;

import java.util.List;
import com.ruoyi.newModule.domain.SysReli1;

/**
 * 热力Service接口
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public interface ISysReli1Service 
{
    /**
     * 查询热力
     * 
     * @param activeEnergyDeliveredReceived 热力主键
     * @return 热力
     */
    public SysReli1 selectSysReli1ByActiveEnergyDeliveredReceived(String activeEnergyDeliveredReceived);

    /**
     * 查询热力列表
     * 
     * @param sysReli1 热力
     * @return 热力集合
     */
    public List<SysReli1> selectSysReli1List(SysReli1 sysReli1);

    /**
     * 新增热力
     * 
     * @param sysReli1 热力
     * @return 结果
     */
    public int insertSysReli1(SysReli1 sysReli1);

    /**
     * 修改热力
     * 
     * @param sysReli1 热力
     * @return 结果
     */
    public int updateSysReli1(SysReli1 sysReli1);

    /**
     * 批量删除热力
     * 
     * @param activeEnergyDeliveredReceiveds 需要删除的热力主键集合
     * @return 结果
     */
    public int deleteSysReli1ByActiveEnergyDeliveredReceiveds(String[] activeEnergyDeliveredReceiveds);

    /**
     * 删除热力信息
     * 
     * @param activeEnergyDeliveredReceived 热力主键
     * @return 结果
     */
    public int deleteSysReli1ByActiveEnergyDeliveredReceived(String activeEnergyDeliveredReceived);
}
