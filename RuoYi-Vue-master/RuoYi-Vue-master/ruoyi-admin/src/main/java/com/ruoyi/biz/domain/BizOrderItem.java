package com.ruoyi.biz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import java.math.BigDecimal;

/**
 * 订单商品明细对象 biz_order_item
 *
 * @author ruoyi
 * @date 2026-03-23
 */
public class BizOrderItem extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 明细ID */
    private Long id;

    /** 关联订单ID */
    @Excel(name = "关联订单ID")
    private Long orderId;

    /** 关联商品ID */
    @Excel(name = "关联商品ID")
    private Long productId;

    /** 商品名称 */
    @Excel(name = "商品名称")
    private String productName;

    /** 商品单价 */
    @Excel(name = "商品单价")
    private BigDecimal price;

    /** 购买数量 */
    @Excel(name = "购买数量")
    private Integer quantity;

    /** 商品总价 */
    @Excel(name = "商品总价")
    private BigDecimal totalPrice;

    /** 是否环保包装（0否/1是） */
    @Excel(name = "是否环保包装", readConverterExp = "0=否/1=是")
    private Long isEcoPackage;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setOrderId(Long orderId)
    {
        this.orderId = orderId;
    }

    public Long getOrderId()
    {
        return orderId;
    }

    public void setProductId(Long productId)
    {
        this.productId = productId;
    }

    public Long getProductId()
    {
        return productId;
    }

    public void setProductName(String productName)
    {
        this.productName = productName;
    }

    public String getProductName()
    {
        return productName;
    }

    public void setPrice(BigDecimal price)
    {
        this.price = price;
    }

    public BigDecimal getPrice()
    {
        return price;
    }

    public void setQuantity(Integer quantity)
    {
        this.quantity = quantity;
    }

    public Integer getQuantity()
    {
        return quantity;
    }

    public void setTotalPrice(BigDecimal totalPrice)
    {
        this.totalPrice = totalPrice;
    }

    public BigDecimal getTotalPrice()
    {
        return totalPrice;
    }

    public void setIsEcoPackage(Long isEcoPackage)
    {
        this.isEcoPackage = isEcoPackage;
    }

    public Long getIsEcoPackage()
    {
        return isEcoPackage;
    }

    /**
     * 计算商品总价（业务方法）
     */
    public void calculateTotalPrice() {
        if (this.price != null && this.quantity != null) {
            this.totalPrice = this.price.multiply(new BigDecimal(this.quantity));
        }
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("orderId", getOrderId())
                .append("productId", getProductId())
                .append("productName", getProductName())
                .append("price", getPrice())
                .append("quantity", getQuantity())
                .append("totalPrice", getTotalPrice())
                .append("isEcoPackage", getIsEcoPackage())
                .append("createTime", getCreateTime())
                .toString();
    }
}