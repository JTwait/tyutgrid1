package com.ruoyi.newModule.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 订单表对象 module_order
 * 
 * @author ruoyi
 * @date 2024-10-16
 */
public class ModuleOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 订单号 */
    @Excel(name = "订单号")
    private String number;

    /** 买方id */
    @Excel(name = "买方id")
    private Long userId;

    /** 买方用户名 */
    @Excel(name = "买方用户名")
    private String userName;

    /** 买方地址 */
    @Excel(name = "买方地址")
    private String userAccountAddress;

    /** 卖方id */
    @Excel(name = "卖方id")
    private Long sellerId;

    /** 卖方用户名 */
    @Excel(name = "卖方用户名")
    private String sellerName;

    /** 卖方地址 */
    @Excel(name = "卖方地址")
    private String sellerAccountAddress;

    /** 购买数量 */
    @Excel(name = "购买数量")
    private Long buyContent;

    /** 购买时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "购买时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date buyTime;

    /** 实付金额 */
    @Excel(name = "实付金额")
    private Long amount;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setNumber(String number) 
    {
        this.number = number;
    }

    public String getNumber() 
    {
        return number;
    }
    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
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
    public void setSellerId(Long sellerId) 
    {
        this.sellerId = sellerId;
    }

    public Long getSellerId() 
    {
        return sellerId;
    }
    public void setSellerName(String sellerName) 
    {
        this.sellerName = sellerName;
    }

    public String getSellerName() 
    {
        return sellerName;
    }
    public void setSellerAccountAddress(String sellerAccountAddress) 
    {
        this.sellerAccountAddress = sellerAccountAddress;
    }

    public String getSellerAccountAddress() 
    {
        return sellerAccountAddress;
    }
    public void setBuyContent(Long buyContent) 
    {
        this.buyContent = buyContent;
    }

    public Long getBuyContent() 
    {
        return buyContent;
    }
    public void setBuyTime(Date buyTime) 
    {
        this.buyTime = buyTime;
    }

    public Date getBuyTime() 
    {
        return buyTime;
    }
    public void setAmount(Long amount) 
    {
        this.amount = amount;
    }

    public Long getAmount() 
    {
        return amount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("number", getNumber())
            .append("userId", getUserId())
            .append("userName", getUserName())
            .append("userAccountAddress", getUserAccountAddress())
            .append("sellerId", getSellerId())
            .append("sellerName", getSellerName())
            .append("sellerAccountAddress", getSellerAccountAddress())
            .append("buyContent", getBuyContent())
            .append("buyTime", getBuyTime())
            .append("amount", getAmount())
            .append("remark", getRemark())
            .toString();
    }
}
