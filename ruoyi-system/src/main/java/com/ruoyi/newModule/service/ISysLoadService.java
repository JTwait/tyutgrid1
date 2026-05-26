package com.ruoyi.newModule.service;

import java.util.List;
import com.ruoyi.newModule.domain.SysLoad;

/**
 * 负荷Service接口
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public interface ISysLoadService 
{
    /**
     * 查询负荷
     * 
     * @param id 负荷主键
     * @return 负荷
     */
    public SysLoad selectSysLoadById(Integer id);

    /**
     * 查询负荷列表
     * 
     * @param sysLoad 负荷
     * @return 负荷集合
     */
    public List<SysLoad> selectSysLoadList(SysLoad sysLoad);

    /**
     * 新增负荷
     * 
     * @param sysLoad 负荷
     * @return 结果
     */
    public int insertSysLoad(SysLoad sysLoad);

    /**
     * 修改负荷
     * 
     * @param sysLoad 负荷
     * @return 结果
     */
    public int updateSysLoad(SysLoad sysLoad);

    /**
     * 批量删除负荷
     * 
     * @param ids 需要删除的负荷主键集合
     * @return 结果
     */
    public int deleteSysLoadByIds(Integer[] ids);

    /**
     * 删除负荷信息
     * 
     * @param id 负荷主键
     * @return 结果
     */
    public int deleteSysLoadById(Integer id);
}
