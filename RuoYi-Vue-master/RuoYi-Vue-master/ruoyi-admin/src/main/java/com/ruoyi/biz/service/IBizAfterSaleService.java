package com.ruoyi.biz.service;

import java.util.List;
import com.ruoyi.biz.domain.BizAfterSale;

/**
 * 售后Service接口
 * 
 * @author ruoyi
 * @date 2026-03-22
 */
public interface IBizAfterSaleService 
{
    /**
     * 查询售后
     * 
     * @param id 售后主键
     * @return 售后
     */
    public BizAfterSale selectBizAfterSaleById(Long id);

    /**
     * 查询售后列表
     * 
     * @param bizAfterSale 售后
     * @return 售后集合
     */
    public List<BizAfterSale> selectBizAfterSaleList(BizAfterSale bizAfterSale);

    /**
     * 新增售后
     * 
     * @param bizAfterSale 售后
     * @return 结果
     */
    public int insertBizAfterSale(BizAfterSale bizAfterSale);

    /**
     * 修改售后
     * 
     * @param bizAfterSale 售后
     * @return 结果
     */
    public int updateBizAfterSale(BizAfterSale bizAfterSale);

    /**
     * 批量删除售后
     * 
     * @param ids 需要删除的售后主键集合
     * @return 结果
     */
    public int deleteBizAfterSaleByIds(Long[] ids);

    /**
     * 删除售后信息
     * 
     * @param id 售后主键
     * @return 结果
     */
    public int deleteBizAfterSaleById(Long id);
}
