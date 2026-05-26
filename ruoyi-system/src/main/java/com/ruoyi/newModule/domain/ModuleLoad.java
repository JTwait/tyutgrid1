package com.ruoyi.newModule.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 负荷数据对象 module_load
 * 
 * @author ruoyi
 * @date 2024-09-04
 */
public class ModuleLoad extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Integer id;

    /** 日期 */
    @Excel(name = "日期")
    private String date;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load0;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load2;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load3;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load6;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load7;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load8;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load11;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load14;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load15;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load17;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load19;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load20;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load22;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load23;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load24;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load25;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load26;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load27;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load28;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load30;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Double load38;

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
    public void setLoad0(Double load0) 
    {
        this.load0 = load0;
    }

    public Double getLoad0() 
    {
        return load0;
    }
    public void setLoad2(Double load2) 
    {
        this.load2 = load2;
    }

    public Double getLoad2() 
    {
        return load2;
    }
    public void setLoad3(Double load3) 
    {
        this.load3 = load3;
    }

    public Double getLoad3() 
    {
        return load3;
    }
    public void setLoad6(Double load6) 
    {
        this.load6 = load6;
    }

    public Double getLoad6() 
    {
        return load6;
    }
    public void setLoad7(Double load7) 
    {
        this.load7 = load7;
    }

    public Double getLoad7() 
    {
        return load7;
    }
    public void setLoad8(Double load8) 
    {
        this.load8 = load8;
    }

    public Double getLoad8() 
    {
        return load8;
    }
    public void setLoad11(Double load11) 
    {
        this.load11 = load11;
    }

    public Double getLoad11() 
    {
        return load11;
    }
    public void setLoad14(Double load14) 
    {
        this.load14 = load14;
    }

    public Double getLoad14() 
    {
        return load14;
    }
    public void setLoad15(Double load15) 
    {
        this.load15 = load15;
    }

    public Double getLoad15() 
    {
        return load15;
    }
    public void setLoad17(Double load17) 
    {
        this.load17 = load17;
    }

    public Double getLoad17() 
    {
        return load17;
    }
    public void setLoad19(Double load19) 
    {
        this.load19 = load19;
    }

    public Double getLoad19() 
    {
        return load19;
    }
    public void setLoad20(Double load20) 
    {
        this.load20 = load20;
    }

    public Double getLoad20() 
    {
        return load20;
    }
    public void setLoad22(Double load22) 
    {
        this.load22 = load22;
    }

    public Double getLoad22() 
    {
        return load22;
    }
    public void setLoad23(Double load23) 
    {
        this.load23 = load23;
    }

    public Double getLoad23() 
    {
        return load23;
    }
    public void setLoad24(Double load24) 
    {
        this.load24 = load24;
    }

    public Double getLoad24() 
    {
        return load24;
    }
    public void setLoad25(Double load25) 
    {
        this.load25 = load25;
    }

    public Double getLoad25() 
    {
        return load25;
    }
    public void setLoad26(Double load26) 
    {
        this.load26 = load26;
    }

    public Double getLoad26() 
    {
        return load26;
    }
    public void setLoad27(Double load27) 
    {
        this.load27 = load27;
    }

    public Double getLoad27() 
    {
        return load27;
    }
    public void setLoad28(Double load28) 
    {
        this.load28 = load28;
    }

    public Double getLoad28() 
    {
        return load28;
    }
    public void setLoad30(Double load30) 
    {
        this.load30 = load30;
    }

    public Double getLoad30() 
    {
        return load30;
    }
    public void setLoad38(Double load38) 
    {
        this.load38 = load38;
    }

    public Double getLoad38() 
    {
        return load38;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("date", getDate())
            .append("load0", getLoad0())
            .append("load2", getLoad2())
            .append("load3", getLoad3())
            .append("load6", getLoad6())
            .append("load7", getLoad7())
            .append("load8", getLoad8())
            .append("load11", getLoad11())
            .append("load14", getLoad14())
            .append("load15", getLoad15())
            .append("load17", getLoad17())
            .append("load19", getLoad19())
            .append("load20", getLoad20())
            .append("load22", getLoad22())
            .append("load23", getLoad23())
            .append("load24", getLoad24())
            .append("load25", getLoad25())
            .append("load26", getLoad26())
            .append("load27", getLoad27())
            .append("load28", getLoad28())
            .append("load30", getLoad30())
            .append("load38", getLoad38())
            .toString();
    }
}
