package com.ruoyi.newModule.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 区间预测对象 sys_newwind
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public class SysNewwind extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Integer id;

    /**  */
    @Excel(name = "")
    private String date;

    /**  */
    @Excel(name = "")
    private String a;

    /**  */
    @Excel(name = "")
    private String b;

    /**  */
    @Excel(name = "")
    private String c;

    /**  */
    @Excel(name = "")
    private String d;

    /**  */
    @Excel(name = "")
    private String e;

    /**  */
    @Excel(name = "")
    private String f;

    /**  */
    @Excel(name = "")
    private String g;

    /**  */
    @Excel(name = "")
    private String h;

    /**  */
    @Excel(name = "")
    private String power;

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
    public void setA(String a) 
    {
        this.a = a;
    }

    public String getA() 
    {
        return a;
    }
    public void setB(String b) 
    {
        this.b = b;
    }

    public String getB() 
    {
        return b;
    }
    public void setC(String c) 
    {
        this.c = c;
    }

    public String getC() 
    {
        return c;
    }
    public void setD(String d) 
    {
        this.d = d;
    }

    public String getD() 
    {
        return d;
    }
    public void setE(String e) 
    {
        this.e = e;
    }

    public String getE() 
    {
        return e;
    }
    public void setF(String f) 
    {
        this.f = f;
    }

    public String getF() 
    {
        return f;
    }
    public void setG(String g) 
    {
        this.g = g;
    }

    public String getG() 
    {
        return g;
    }
    public void setH(String h) 
    {
        this.h = h;
    }

    public String getH() 
    {
        return h;
    }
    public void setPower(String power) 
    {
        this.power = power;
    }

    public String getPower() 
    {
        return power;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("date", getDate())
            .append("a", getA())
            .append("b", getB())
            .append("c", getC())
            .append("d", getD())
            .append("e", getE())
            .append("f", getF())
            .append("g", getG())
            .append("h", getH())
            .append("power", getPower())
            .toString();
    }
}
