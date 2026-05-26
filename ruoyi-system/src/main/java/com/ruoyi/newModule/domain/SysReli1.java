package com.ruoyi.newModule.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 热力对象 sys_reli1
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public class SysReli1 extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String activeEnergyDeliveredReceived;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String currentPhaseAverage;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String activePower;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String windSpeed;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String weatherTemperatureCelsius;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String weatherRelativeHumidity;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String globalHorizontalRadiation;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String diffuseHorizontalRadiation;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String windDirection;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String weatherDailyRainfall;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String radiationGlobalTilted;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String radiationDiffuseTilted;

    public void setActiveEnergyDeliveredReceived(String activeEnergyDeliveredReceived) 
    {
        this.activeEnergyDeliveredReceived = activeEnergyDeliveredReceived;
    }

    public String getActiveEnergyDeliveredReceived() 
    {
        return activeEnergyDeliveredReceived;
    }
    public void setCurrentPhaseAverage(String currentPhaseAverage) 
    {
        this.currentPhaseAverage = currentPhaseAverage;
    }

    public String getCurrentPhaseAverage() 
    {
        return currentPhaseAverage;
    }
    public void setActivePower(String activePower) 
    {
        this.activePower = activePower;
    }

    public String getActivePower() 
    {
        return activePower;
    }
    public void setWindSpeed(String windSpeed) 
    {
        this.windSpeed = windSpeed;
    }

    public String getWindSpeed() 
    {
        return windSpeed;
    }
    public void setWeatherTemperatureCelsius(String weatherTemperatureCelsius) 
    {
        this.weatherTemperatureCelsius = weatherTemperatureCelsius;
    }

    public String getWeatherTemperatureCelsius() 
    {
        return weatherTemperatureCelsius;
    }
    public void setWeatherRelativeHumidity(String weatherRelativeHumidity) 
    {
        this.weatherRelativeHumidity = weatherRelativeHumidity;
    }

    public String getWeatherRelativeHumidity() 
    {
        return weatherRelativeHumidity;
    }
    public void setGlobalHorizontalRadiation(String globalHorizontalRadiation) 
    {
        this.globalHorizontalRadiation = globalHorizontalRadiation;
    }

    public String getGlobalHorizontalRadiation() 
    {
        return globalHorizontalRadiation;
    }
    public void setDiffuseHorizontalRadiation(String diffuseHorizontalRadiation) 
    {
        this.diffuseHorizontalRadiation = diffuseHorizontalRadiation;
    }

    public String getDiffuseHorizontalRadiation() 
    {
        return diffuseHorizontalRadiation;
    }
    public void setWindDirection(String windDirection) 
    {
        this.windDirection = windDirection;
    }

    public String getWindDirection() 
    {
        return windDirection;
    }
    public void setWeatherDailyRainfall(String weatherDailyRainfall) 
    {
        this.weatherDailyRainfall = weatherDailyRainfall;
    }

    public String getWeatherDailyRainfall() 
    {
        return weatherDailyRainfall;
    }
    public void setRadiationGlobalTilted(String radiationGlobalTilted) 
    {
        this.radiationGlobalTilted = radiationGlobalTilted;
    }

    public String getRadiationGlobalTilted() 
    {
        return radiationGlobalTilted;
    }
    public void setRadiationDiffuseTilted(String radiationDiffuseTilted) 
    {
        this.radiationDiffuseTilted = radiationDiffuseTilted;
    }

    public String getRadiationDiffuseTilted() 
    {
        return radiationDiffuseTilted;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("activeEnergyDeliveredReceived", getActiveEnergyDeliveredReceived())
            .append("currentPhaseAverage", getCurrentPhaseAverage())
            .append("activePower", getActivePower())
            .append("windSpeed", getWindSpeed())
            .append("weatherTemperatureCelsius", getWeatherTemperatureCelsius())
            .append("weatherRelativeHumidity", getWeatherRelativeHumidity())
            .append("globalHorizontalRadiation", getGlobalHorizontalRadiation())
            .append("diffuseHorizontalRadiation", getDiffuseHorizontalRadiation())
            .append("windDirection", getWindDirection())
            .append("weatherDailyRainfall", getWeatherDailyRainfall())
            .append("radiationGlobalTilted", getRadiationGlobalTilted())
            .append("radiationDiffuseTilted", getRadiationDiffuseTilted())
            .toString();
    }
}
