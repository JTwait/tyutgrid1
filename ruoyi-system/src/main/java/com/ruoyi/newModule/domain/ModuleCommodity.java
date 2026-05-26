package com.ruoyi.newModule.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 能源信息表对象 module_commodity
 * 
 * @author ruoyi
 * @date 2024-10-17
 */
public class ModuleCommodity extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** 上架人 */
    @Excel(name = "上架人")
    private String userName;

    /** 上架地址 */
    @Excel(name = "上架地址")
    private String userAccountAddress;

    /** 库存 */
    @Excel(name = "库存")
    private Long stock;

    /** 上架数量 */
    @Excel(name = "上架数量")
    private Long number;

    /** 上架价格 */
    @Excel(name = "上架价格")
    private Long price;

    public String getSellingRegions() {
        return sellingRegions;
    }

    public void setSellingRegions(String sellingRegions) {
        this.sellingRegions = sellingRegions;
    }

    public String getSalesPeriod() {
        return salesPeriod;
    }

    public void setSalesPeriod(String salesPeriod) {
        this.salesPeriod = salesPeriod;
    }

    /** 售卖地区 */
    @Excel(name = "售卖地区")
    private String sellingRegions;

    /** 售卖时段 */
    @Excel(name = "售卖时段")
    private String salesPeriod;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setUserName(String userName) 
    {
        this.userName = userName;
    }

    public String getUserName() 
    {
        return userName;
    }
    public void setUserAccountAddress(String userAccountAddress) 
    {
        this.userAccountAddress = userAccountAddress;
    }

    public String getUserAccountAddress() 
    {
        return userAccountAddress;
    }
    public void setStock(Long stock) 
    {
        this.stock = stock;
    }

    public Long getStock() 
    {
        return stock;
    }
    public void setNumber(Long number) 
    {
        this.number = number;
    }

    public Long getNumber() 
    {
        return number;
    }
    public void setPrice(Long price) 
    {
        this.price = price;
    }

    public Long getPrice() 
    {
        return price;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userName", getUserName())
            .append("userAccountAddress", getUserAccountAddress())
            .append("stock", getStock())
            .append("number", getNumber())
            .append("price", getPrice())
            .append("sellingRegions", getSellingRegions())
            .append("salesPeriod", getSalesPeriod())
            .append("createTime", getCreateTime())
            .append("remark", getRemark())
            .toString();
    }
}
