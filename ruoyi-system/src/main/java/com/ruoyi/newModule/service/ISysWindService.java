package com.ruoyi.newModule.service;

import java.util.Date;
import java.util.List;
import com.ruoyi.newModule.domain.SysWind;

/**
 * 风电历史数据Service接口
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public interface ISysWindService 
{
    /**
     * 查询风电历史数据
     * 
     * @param TIME 风电历史数据主键
     * @return 风电历史数据
     */
    public SysWind selectSysWindByTIME(Date TIME);

    /**
     * 查询风电历史数据列表
     * 
     * @param sysWind 风电历史数据
     * @return 风电历史数据集合
     */
    public List<SysWind> selectSysWindList(SysWind sysWind);

    /**
     * 新增风电历史数据
     * 
     * @param sysWind 风电历史数据
     * @return 结果
     */
    public int insertSysWind(SysWind sysWind);

    /**
     * 修改风电历史数据
     * 
     * @param sysWind 风电历史数据
     * @return 结果
     */
    public int updateSysWind(SysWind sysWind);

    /**
     * 批量删除风电历史数据
     * 
     * @param TIMEs 需要删除的风电历史数据主键集合
     * @return 结果
     */
    public int deleteSysWindByTIMEs(Date[] TIMEs);

    /**
     * 删除风电历史数据信息
     * 
     * @param TIME 风电历史数据主键
     * @return 结果
     */
    public int deleteSysWindByTIME(Date TIME);
}
