package com.ruoyi.newModule.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 光伏功率历史数据对象 module_pv
 * 
 * @author ruoyi
 * @date 2024-09-24
 */
public class ModulePv extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Integer id;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String date;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double pv1;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double pv2;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double pv3;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setDate(String date) 
    {
        this.date = date;
    }

    public String getDate() 
    {
        return date;
    }
    public void setPv1(Double pv1) 
    {
        this.pv1 = pv1;
    }

    public Double getPv1() 
    {
        return pv1;
    }
    public void setPv2(Double pv2) 
    {
        this.pv2 = pv2;
    }

    public Double getPv2() 
    {
        return pv2;
    }
    public void setPv3(Double pv3) 
    {
        this.pv3 = pv3;
    }

    public Double getPv3() 
    {
        return pv3;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("date", getDate())
            .append("pv1", getPv1())
            .append("pv2", getPv2())
            .append("pv3", getPv3())
            .toString();
    }
}
