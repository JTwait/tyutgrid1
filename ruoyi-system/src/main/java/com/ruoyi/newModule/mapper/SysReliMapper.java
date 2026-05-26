package com.ruoyi.newModule.mapper;

import java.util.List;
import com.ruoyi.newModule.domain.SysReli;

/**
 * 相关性分析Mapper接口
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public interface SysReliMapper 
{
    /**
     * 查询相关性分析
     * 
     * @param WS10 相关性分析主键
     * @return 相关性分析
     */
    public SysReli selectSysReliByWS10(String WS10);

    /**
     * 查询相关性分析列表
     * 
     * @param sysReli 相关性分析
     * @return 相关性分析集合
     */
    public List<SysReli> selectSysReliList(SysReli sysReli);

    /**
     * 新增相关性分析
     * 
     * @param sysReli 相关性分析
     * @return 结果
     */
    public int insertSysReli(SysReli sysReli);

    /**
     * 修改相关性分析
     * 
     * @param sysReli 相关性分析
     * @return 结果
     */
    public int updateSysReli(SysReli sysReli);

    /**
     * 删除相关性分析
     * 
     * @param WS10 相关性分析主键
     * @return 结果
     */
    public int deleteSysReliByWS10(String WS10);

    /**
     * 批量删除相关性分析
     * 
     * @param WS10s 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysReliByWS10s(String[] WS10s);
}
