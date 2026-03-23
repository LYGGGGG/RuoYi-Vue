package com.ruoyi.biz.mapper;

import java.util.List;
import com.ruoyi.biz.domain.BizOrderItem;

/**
 * 订单商品明细Mapper接口
 *
 * @author ruoyi
 * @date 2026-03-23
 */
public interface BizOrderItemMapper
{
    /**
     * 查询订单商品明细
     *
     * @param id 订单商品明细主键
     * @return 订单商品明细
     */
    public BizOrderItem selectBizOrderItemById(Long id);

    /**
     * 根据订单ID查询商品明细列表
     *
     * @param orderId 订单ID
     * @return 订单商品明细集合
     */
    public List<BizOrderItem> selectBizOrderItemByOrderId(Long orderId);

    /**
     * 查询订单商品明细列表
     *
     * @param bizOrderItem 订单商品明细
     * @return 订单商品明细集合
     */
    public List<BizOrderItem> selectBizOrderItemList(BizOrderItem bizOrderItem);

    /**
     * 新增订单商品明细
     *
     * @param bizOrderItem 订单商品明细
     * @return 结果
     */
    public int insertBizOrderItem(BizOrderItem bizOrderItem);

    /**
     * 修改订单商品明细
     *
     * @param bizOrderItem 订单商品明细
     * @return 结果
     */
    public int updateBizOrderItem(BizOrderItem bizOrderItem);

    /**
     * 删除订单商品明细
     *
     * @param id 订单商品明细主键
     * @return 结果
     */
    public int deleteBizOrderItemById(Long id);

    /**
     * 批量删除订单商品明细
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizOrderItemByIds(Long[] ids);

    /**
     * 批量删除订单商品明细（根据订单ID）
     *
     * @param orderIds 订单ID数组
     * @return 结果
     */
    public int deleteBizOrderItemByOrderIds(Long[] orderIds);
}