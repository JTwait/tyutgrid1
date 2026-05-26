package com.ruoyi.newModule.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 优化调度数据对象 module_optimize_scheduling
 * 
 * @author ruoyi
 * @date 2024-09-26
 */
public class ModuleOptimizeScheduling extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Integer id;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double time;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double grid;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double wind;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double pv;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double battery;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setTime(Double time) 
    {
        this.time = time;
    }

    public Double getTime() 
    {
        return time;
    }
    public void setLoad(Double load) 
    {
        this.load = load;
    }

    public Double getLoad() 
    {
        return load;
    }
    public void setGrid(Double grid) 
    {
        this.grid = grid;
    }

    public Double getGrid() 
    {
        return grid;
    }
    public void setWind(Double wind) 
    {
        this.wind = wind;
    }

    public Double getWind() 
    {
        return wind;
    }
    public void setPv(Double pv) 
    {
        this.pv = pv;
    }

    public Double getPv() 
    {
        return pv;
    }
    public void setBattery(Double battery) 
    {
        this.battery = battery;
    }

    public Double getBattery() 
    {
        return battery;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("time", getTime())
            .append("load", getLoad())
            .append("grid", getGrid())
            .append("wind", getWind())
            .append("pv", getPv())
            .append("battery", getBattery())
            .toString();
    }
}
