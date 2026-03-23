package com.ruoyi.biz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 售后对象 biz_after_sale
 * 
 * @author ruoyi
 * @date 2026-03-22
 */
public class BizAfterSale extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 售后ID */
    private Long id;

    /** 关联订单ID */
    @Excel(name = "关联订单ID")
    private Long orderId;

    /** 售后原因 */
    @Excel(name = "售后原因")
    private String reason;

    /** 售后状态（处理中/已完成/已取消） */
    @Excel(name = "售后状态", readConverterExp = "处=理中/已完成/已取消")
    private String status;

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

    public void setReason(String reason) 
    {
        this.reason = reason;
    }

    public String getReason() 
    {
        return reason;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderId", getOrderId())
            .append("reason", getReason())
            .append("status", getStatus())
            .append("createTime", getCreateTime())
            .toString();
    }
}
