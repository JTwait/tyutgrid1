package com.ruoyi.newModule.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 光伏风电负荷气象数据对象 module_weather_data
 * 
 * @author ruoyi
 * @date 2025-01-20
 */
public class ModuleWeatherData extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Date time;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long pvProduction;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long windProduction;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long consumption;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long spotMarketPrice;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long precip1hMm;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long precipTypeIdx;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long probPrecip1h;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long clearSkyRadW;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long clearSkyEnergy1hJ;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long diffuseRadW;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long diffuseRad1hWh;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long directRadW;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long directRad1hWh;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long globalRadW;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long globalRad1hWh;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long sunshineDuration1hMin;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long sunAzimuthD;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long sunElevationD;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long lowCloudCoverP;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long mediumCloudCoverP;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long highCloudCoverP;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long totalCloudCoverP;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long effectiveCloudCoverP;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long temp;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long relativeHumidity2mP;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long dewPoint2mC;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long windSpeed2mMs;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long windDir2mD;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long t10mC;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long relativeHumidity10mP;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long dewPoint10mC;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long windSpeed10mMs;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long windDir10mD;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long t50mC;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long relativeHumidity50mP;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long dewPoint50mC;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long windSpeed50mMs;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long windDir50mD;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long t100mC;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long relativeHumidity100mP;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long dewPoint100mC;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long windSpeed100mMs;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long windDir100mD;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setTime(Date time) 
    {
        this.time = time;
    }

    public Date getTime() 
    {
        return time;
    }
    public void setPvProduction(Long pvProduction) 
    {
        this.pvProduction = pvProduction;
    }

    public Long getPvProduction() 
    {
        return pvProduction;
    }
    public void setWindProduction(Long windProduction) 
    {
        this.windProduction = windProduction;
    }

    public Long getWindProduction() 
    {
        return windProduction;
    }
    public void setConsumption(Long consumption) 
    {
        this.consumption = consumption;
    }

    public Long getConsumption() 
    {
        return consumption;
    }
    public void setSpotMarketPrice(Long spotMarketPrice) 
    {
        this.spotMarketPrice = spotMarketPrice;
    }

    public Long getSpotMarketPrice() 
    {
        return spotMarketPrice;
    }
    public void setPrecip1hMm(Long precip1hMm) 
    {
        this.precip1hMm = precip1hMm;
    }

    public Long getPrecip1hMm() 
    {
        return precip1hMm;
    }
    public void setPrecipTypeIdx(Long precipTypeIdx) 
    {
        this.precipTypeIdx = precipTypeIdx;
    }

    public Long getPrecipTypeIdx() 
    {
        return precipTypeIdx;
    }
    public void setProbPrecip1h(Long probPrecip1h) 
    {
        this.probPrecip1h = probPrecip1h;
    }

    public Long getProbPrecip1h() 
    {
        return probPrecip1h;
    }
    public void setClearSkyRadW(Long clearSkyRadW) 
    {
        this.clearSkyRadW = clearSkyRadW;
    }

    public Long getClearSkyRadW() 
    {
        return clearSkyRadW;
    }
    public void setClearSkyEnergy1hJ(Long clearSkyEnergy1hJ) 
    {
        this.clearSkyEnergy1hJ = clearSkyEnergy1hJ;
    }

    public Long getClearSkyEnergy1hJ() 
    {
        return clearSkyEnergy1hJ;
    }
    public void setDiffuseRadW(Long diffuseRadW) 
    {
        this.diffuseRadW = diffuseRadW;
    }

    public Long getDiffuseRadW() 
    {
        return diffuseRadW;
    }
    public void setDiffuseRad1hWh(Long diffuseRad1hWh) 
    {
        this.diffuseRad1hWh = diffuseRad1hWh;
    }

    public Long getDiffuseRad1hWh() 
    {
        return diffuseRad1hWh;
    }
    public void setDirectRadW(Long directRadW) 
    {
        this.directRadW = directRadW;
    }

    public Long getDirectRadW() 
    {
        return directRadW;
    }
    public void setDirectRad1hWh(Long directRad1hWh) 
    {
        this.directRad1hWh = directRad1hWh;
    }

    public Long getDirectRad1hWh() 
    {
        return directRad1hWh;
    }
    public void setGlobalRadW(Long globalRadW) 
    {
        this.globalRadW = globalRadW;
    }

    public Long getGlobalRadW() 
    {
        return globalRadW;
    }
    public void setGlobalRad1hWh(Long globalRad1hWh) 
    {
        this.globalRad1hWh = globalRad1hWh;
    }

    public Long getGlobalRad1hWh() 
    {
        return globalRad1hWh;
    }
    public void setSunshineDuration1hMin(Long sunshineDuration1hMin) 
    {
        this.sunshineDuration1hMin = sunshineDuration1hMin;
    }

    public Long getSunshineDuration1hMin() 
    {
        return sunshineDuration1hMin;
    }
    public void setSunAzimuthD(Long sunAzimuthD) 
    {
        this.sunAzimuthD = sunAzimuthD;
    }

    public Long getSunAzimuthD() 
    {
        return sunAzimuthD;
    }
    public void setSunElevationD(Long sunElevationD) 
    {
        this.sunElevationD = sunElevationD;
    }

    public Long getSunElevationD() 
    {
        return sunElevationD;
    }
    public void setLowCloudCoverP(Long lowCloudCoverP) 
    {
        this.lowCloudCoverP = lowCloudCoverP;
    }

    public Long getLowCloudCoverP() 
    {
        return lowCloudCoverP;
    }
    public void setMediumCloudCoverP(Long mediumCloudCoverP) 
    {
        this.mediumCloudCoverP = mediumCloudCoverP;
    }

    public Long getMediumCloudCoverP() 
    {
        return mediumCloudCoverP;
    }
    public void setHighCloudCoverP(Long highCloudCoverP) 
    {
        this.highCloudCoverP = highCloudCoverP;
    }

    public Long getHighCloudCoverP() 
    {
        return highCloudCoverP;
    }
    public void setTotalCloudCoverP(Long totalCloudCoverP) 
    {
        this.totalCloudCoverP = totalCloudCoverP;
    }

    public Long getTotalCloudCoverP() 
    {
        return totalCloudCoverP;
    }
    public void setEffectiveCloudCoverP(Long effectiveCloudCoverP) 
    {
        this.effectiveCloudCoverP = effectiveCloudCoverP;
    }

    public Long getEffectiveCloudCoverP() 
    {
        return effectiveCloudCoverP;
    }
    public void setTemp(Long temp) 
    {
        this.temp = temp;
    }

    public Long getTemp() 
    {
        return temp;
    }
    public void setRelativeHumidity2mP(Long relativeHumidity2mP) 
    {
        this.relativeHumidity2mP = relativeHumidity2mP;
    }

    public Long getRelativeHumidity2mP() 
    {
        return relativeHumidity2mP;
    }
    public void setDewPoint2mC(Long dewPoint2mC) 
    {
        this.dewPoint2mC = dewPoint2mC;
    }

    public Long getDewPoint2mC() 
    {
        return dewPoint2mC;
    }
    public void setWindSpeed2mMs(Long windSpeed2mMs) 
    {
        this.windSpeed2mMs = windSpeed2mMs;
    }

    public Long getWindSpeed2mMs() 
    {
        return windSpeed2mMs;
    }
    public void setWindDir2mD(Long windDir2mD) 
    {
        this.windDir2mD = windDir2mD;
    }

    public Long getWindDir2mD() 
    {
        return windDir2mD;
    }
    public void setT10mC(Long t10mC) 
    {
        this.t10mC = t10mC;
    }

    public Long getT10mC() 
    {
        return t10mC;
    }
    public void setRelativeHumidity10mP(Long relativeHumidity10mP) 
    {
        this.relativeHumidity10mP = relativeHumidity10mP;
    }

    public Long getRelativeHumidity10mP() 
    {
        return relativeHumidity10mP;
    }
    public void setDewPoint10mC(Long dewPoint10mC) 
    {
        this.dewPoint10mC = dewPoint10mC;
    }

    public Long getDewPoint10mC() 
    {
        return dewPoint10mC;
    }
    public void setWindSpeed10mMs(Long windSpeed10mMs) 
    {
        this.windSpeed10mMs = windSpeed10mMs;
    }

    public Long getWindSpeed10mMs() 
    {
        return windSpeed10mMs;
    }
    public void setWindDir10mD(Long windDir10mD) 
    {
        this.windDir10mD = windDir10mD;
    }

    public Long getWindDir10mD() 
    {
        return windDir10mD;
    }
    public void setT50mC(Long t50mC) 
    {
        this.t50mC = t50mC;
    }

    public Long getT50mC() 
    {
        return t50mC;
    }
    public void setRelativeHumidity50mP(Long relativeHumidity50mP) 
    {
        this.relativeHumidity50mP = relativeHumidity50mP;
    }

    public Long getRelativeHumidity50mP() 
    {
        return relativeHumidity50mP;
    }
    public void setDewPoint50mC(Long dewPoint50mC) 
    {
        this.dewPoint50mC = dewPoint50mC;
    }

    public Long getDewPoint50mC() 
    {
        return dewPoint50mC;
    }
    public void setWindSpeed50mMs(Long windSpeed50mMs) 
    {
        this.windSpeed50mMs = windSpeed50mMs;
    }

    public Long getWindSpeed50mMs() 
    {
        return windSpeed50mMs;
    }
    public void setWindDir50mD(Long windDir50mD) 
    {
        this.windDir50mD = windDir50mD;
    }

    public Long getWindDir50mD() 
    {
        return windDir50mD;
    }
    public void setT100mC(Long t100mC) 
    {
        this.t100mC = t100mC;
    }

    public Long getT100mC() 
    {
        return t100mC;
    }
    public void setRelativeHumidity100mP(Long relativeHumidity100mP) 
    {
        this.relativeHumidity100mP = relativeHumidity100mP;
    }

    public Long getRelativeHumidity100mP() 
    {
        return relativeHumidity100mP;
    }
    public void setDewPoint100mC(Long dewPoint100mC) 
    {
        this.dewPoint100mC = dewPoint100mC;
    }

    public Long getDewPoint100mC() 
    {
        return dewPoint100mC;
    }
    public void setWindSpeed100mMs(Long windSpeed100mMs) 
    {
        this.windSpeed100mMs = windSpeed100mMs;
    }

    public Long getWindSpeed100mMs() 
    {
        return windSpeed100mMs;
    }
    public void setWindDir100mD(Long windDir100mD) 
    {
        this.windDir100mD = windDir100mD;
    }

    public Long getWindDir100mD() 
    {
        return windDir100mD;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("time", getTime())
            .append("pvProduction", getPvProduction())
            .append("windProduction", getWindProduction())
            .append("consumption", getConsumption())
            .append("spotMarketPrice", getSpotMarketPrice())
            .append("precip1hMm", getPrecip1hMm())
            .append("precipTypeIdx", getPrecipTypeIdx())
            .append("probPrecip1h", getProbPrecip1h())
            .append("clearSkyRadW", getClearSkyRadW())
            .append("clearSkyEnergy1hJ", getClearSkyEnergy1hJ())
            .append("diffuseRadW", getDiffuseRadW())
            .append("diffuseRad1hWh", getDiffuseRad1hWh())
            .append("directRadW", getDirectRadW())
            .append("directRad1hWh", getDirectRad1hWh())
            .append("globalRadW", getGlobalRadW())
            .append("globalRad1hWh", getGlobalRad1hWh())
            .append("sunshineDuration1hMin", getSunshineDuration1hMin())
            .append("sunAzimuthD", getSunAzimuthD())
            .append("sunElevationD", getSunElevationD())
            .append("lowCloudCoverP", getLowCloudCoverP())
            .append("mediumCloudCoverP", getMediumCloudCoverP())
            .append("highCloudCoverP", getHighCloudCoverP())
            .append("totalCloudCoverP", getTotalCloudCoverP())
            .append("effectiveCloudCoverP", getEffectiveCloudCoverP())
            .append("temp", getTemp())
            .append("relativeHumidity2mP", getRelativeHumidity2mP())
            .append("dewPoint2mC", getDewPoint2mC())
            .append("windSpeed2mMs", getWindSpeed2mMs())
            .append("windDir2mD", getWindDir2mD())
            .append("t10mC", getT10mC())
            .append("relativeHumidity10mP", getRelativeHumidity10mP())
            .append("dewPoint10mC", getDewPoint10mC())
            .append("windSpeed10mMs", getWindSpeed10mMs())
            .append("windDir10mD", getWindDir10mD())
            .append("t50mC", getT50mC())
            .append("relativeHumidity50mP", getRelativeHumidity50mP())
            .append("dewPoint50mC", getDewPoint50mC())
            .append("windSpeed50mMs", getWindSpeed50mMs())
            .append("windDir50mD", getWindDir50mD())
            .append("t100mC", getT100mC())
            .append("relativeHumidity100mP", getRelativeHumidity100mP())
            .append("dewPoint100mC", getDewPoint100mC())
            .append("windSpeed100mMs", getWindSpeed100mMs())
            .append("windDir100mD", getWindDir100mD())
            .toString();
    }
}
