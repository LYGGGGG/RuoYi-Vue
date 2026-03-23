package com.ruoyi.biz.service.impl;

import com.ruoyi.biz.domain.BizOrderItem;
import com.ruoyi.biz.mapper.BizOrderItemMapper;
import com.ruoyi.biz.service.IBizOrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 订单商品明细Service业务层处理
 *
 * @author ruoyi
 * @date 2026-03-23
 */
@Service
public class BizOrderItemServiceImpl implements IBizOrderItemService
{
    @Autowired
    private BizOrderItemMapper bizOrderItemMapper;

    /**
     * 查询订单商品明细
     */
    @Override
    public BizOrderItem selectBizOrderItemById(Long id)
    {
        return bizOrderItemMapper.selectBizOrderItemById(id);
    }

    /**
     * 根据订单ID查询商品明细列表
     */
    @Override
    public List<BizOrderItem> selectBizOrderItemByOrderId(Long orderId)
    {
        return bizOrderItemMapper.selectBizOrderItemByOrderId(orderId);
    }

    /**
     * 查询订单商品明细列表
     */
    @Override
    public List<BizOrderItem> selectBizOrderItemList(BizOrderItem bizOrderItem)
    {
        return bizOrderItemMapper.selectBizOrderItemList(bizOrderItem);
    }

    /**
     * 新增订单商品明细
     */
    @Override
    public int insertBizOrderItem(BizOrderItem bizOrderItem)
    {
        // 计算商品总价
        bizOrderItem.calculateTotalPrice();
        return bizOrderItemMapper.insertBizOrderItem(bizOrderItem);
    }

    /**
     * 修改订单商品明细
     */
    @Override
    public int updateBizOrderItem(BizOrderItem bizOrderItem)
    {
        // 重新计算总价
        bizOrderItem.calculateTotalPrice();
        return bizOrderItemMapper.updateBizOrderItem(bizOrderItem);
    }

    /**
     * 批量删除订单商品明细
     */
    @Override
    public int deleteBizOrderItemByIds(Long[] ids)
    {
        return bizOrderItemMapper.deleteBizOrderItemByIds(ids);
    }

    /**
     * 删除订单商品明细信息
     */
    @Override
    public int deleteBizOrderItemById(Long id)
    {
        return bizOrderItemMapper.deleteBizOrderItemById(id);
    }

    /**
     * 批量新增订单商品明细
     */
    @Override
    public int batchInsertBizOrderItem(List<BizOrderItem> orderItems)
    {
        int count = 0;
        for (BizOrderItem item : orderItems) {
            item.calculateTotalPrice();
            count += bizOrderItemMapper.insertBizOrderItem(item);
        }
        return count;
    }
}