package com.ruoyi.newModule.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 风电历史数据对象 sys_wind
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public class SysWind extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Date TIME;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String WS10;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String DIR10;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String WS30;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String DIR30;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String WS50;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String DIR50;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String WS70;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String DIR70;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String WSHUB;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String DIRHUB;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String TEMP;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String PRESSURE;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String RH;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String POWER;

    public void setTIME(Date TIME) 
    {
        this.TIME = TIME;
    }

    public Date getTIME() 
    {
        return TIME;
    }
    public void setWS10(String WS10) 
    {
        this.WS10 = WS10;
    }

    public String getWS10() 
    {
        return WS10;
    }
    public void setDIR10(String DIR10) 
    {
        this.DIR10 = DIR10;
    }

    public String getDIR10() 
    {
        return DIR10;
    }
    public void setWS30(String WS30) 
    {
        this.WS30 = WS30;
    }

    public String getWS30() 
    {
        return WS30;
    }
    public void setDIR30(String DIR30) 
    {
        this.DIR30 = DIR30;
    }

    public String getDIR30() 
    {
        return DIR30;
    }
    public void setWS50(String WS50) 
    {
        this.WS50 = WS50;
    }

    public String getWS50() 
    {
        return WS50;
    }
    public void setDIR50(String DIR50) 
    {
        this.DIR50 = DIR50;
    }

    public String getDIR50() 
    {
        return DIR50;
    }
    public void setWS70(String WS70) 
    {
        this.WS70 = WS70;
    }

    public String getWS70() 
    {
        return WS70;
    }
    public void setDIR70(String DIR70) 
    {
        this.DIR70 = DIR70;
    }

    public String getDIR70() 
    {
        return DIR70;
    }
    public void setWSHUB(String WSHUB) 
    {
        this.WSHUB = WSHUB;
    }

    public String getWSHUB() 
    {
        return WSHUB;
    }
    public void setDIRHUB(String DIRHUB) 
    {
        this.DIRHUB = DIRHUB;
    }

    public String getDIRHUB() 
    {
        return DIRHUB;
    }
    public void setTEMP(String TEMP) 
    {
        this.TEMP = TEMP;
    }

    public String getTEMP() 
    {
        return TEMP;
    }
    public void setPRESSURE(String PRESSURE) 
    {
        this.PRESSURE = PRESSURE;
    }

    public String getPRESSURE() 
    {
        return PRESSURE;
    }
    public void setRH(String RH) 
    {
        this.RH = RH;
    }

    public String getRH() 
    {
        return RH;
    }
    public void setPOWER(String POWER) 
    {
        this.POWER = POWER;
    }

    public String getPOWER() 
    {
        return POWER;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("TIME", getTIME())
            .append("WS10", getWS10())
            .append("DIR10", getDIR10())
            .append("WS30", getWS30())
            .append("DIR30", getDIR30())
            .append("WS50", getWS50())
            .append("DIR50", getDIR50())
            .append("WS70", getWS70())
            .append("DIR70", getDIR70())
            .append("WSHUB", getWSHUB())
            .append("DIRHUB", getDIRHUB())
            .append("TEMP", getTEMP())
            .append("PRESSURE", getPRESSURE())
            .append("RH", getRH())
            .append("POWER", getPOWER())
            .toString();
    }
}
