package com.ruoyi.newModule.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 点预测对象 sys_test_wind
 * 
 * @author ruoyi
 * @date 2024-09-05
 */
public class SysTestWind extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Integer id;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String testTruth;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String testPred;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setTestTruth(String testTruth) 
    {
        this.testTruth = testTruth;
    }

    public String getTestTruth() 
    {
        return testTruth;
    }
    public void setTestPred(String testPred) 
    {
        this.testPred = testPred;
    }

    public String getTestPred() 
    {
        return testPred;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("testTruth", getTestTruth())
            .append("testPred", getTestPred())
            .toString();
    }
}
