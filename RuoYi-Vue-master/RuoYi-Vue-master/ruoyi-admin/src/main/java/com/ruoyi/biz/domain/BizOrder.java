package com.ruoyi.biz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 订单对象 biz_order
 * 
 * @author ruoyi
 * @date 2026-03-22
 */
public class BizOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单ID */
    private Long id;

    /** 订单编号 */
    @Excel(name = "订单编号")
    private String orderNo;

    /** 关联会员ID */
    @Excel(name = "关联会员ID")
    private Long memberId;

    /** 关联商品ID */
    @Excel(name = "关联商品ID")
    private Long productId;

    /** 是否环保包装（0否/1是） */
    @Excel(name = "是否环保包装", readConverterExp = "0=否/1是")
    private Long isEcoPackage;

    /** 配送类型（自提/配送） */
    @Excel(name = "配送类型", readConverterExp = "自=提/配送")
    private String deliveryType;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setOrderSn(String orderNo)
    {
        this.orderNo = orderNo;
    }

    public String getOrderNo()
    {
        return orderNo;
    }

    public void setMemberId(Long memberId) 
    {
        this.memberId = memberId;
    }

    public Long getMemberId() 
    {
        return memberId;
    }

    public void setProductId(Long productId) 
    {
        this.productId = productId;
    }

    public Long getProductId() 
    {
        return productId;
    }

    public void setIsEcoPackage(Long isEcoPackage) 
    {
        this.isEcoPackage = isEcoPackage;
    }

    public Long getIsEcoPackage() 
    {
        return isEcoPackage;
    }

    public void setDeliveryType(String deliveryType) 
    {
        this.deliveryType = deliveryType;
    }

    public String getDeliveryType() 
    {
        return deliveryType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderNo", getOrderNo())
            .append("memberId", getMemberId())
            .append("productId", getProductId())
            .append("isEcoPackage", getIsEcoPackage())
            .append("deliveryType", getDeliveryType())
            .append("createTime", getCreateTime())
            .toString();
    }
}
