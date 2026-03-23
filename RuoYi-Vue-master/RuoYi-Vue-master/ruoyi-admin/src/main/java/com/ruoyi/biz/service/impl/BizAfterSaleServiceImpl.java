package com.ruoyi.biz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.biz.mapper.BizAfterSaleMapper;
import com.ruoyi.biz.domain.BizAfterSale;
import com.ruoyi.biz.service.IBizAfterSaleService;

/**
 * 售后Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-22
 */
@Service
public class BizAfterSaleServiceImpl implements IBizAfterSaleService 
{
    @Autowired
    private BizAfterSaleMapper bizAfterSaleMapper;

    /**
     * 查询售后
     * 
     * @param id 售后主键
     * @return 售后
     */
    @Override
    public BizAfterSale selectBizAfterSaleById(Long id)
    {
        return bizAfterSaleMapper.selectBizAfterSaleById(id);
    }

    /**
     * 查询售后列表
     * 
     * @param bizAfterSale 售后
     * @return 售后
     */
    @Override
    public List<BizAfterSale> selectBizAfterSaleList(BizAfterSale bizAfterSale)
    {
        return bizAfterSaleMapper.selectBizAfterSaleList(bizAfterSale);
    }

    /**
     * 新增售后
     * 
     * @param bizAfterSale 售后
     * @return 结果
     */
    @Override
    public int insertBizAfterSale(BizAfterSale bizAfterSale)
    {
        bizAfterSale.setCreateTime(DateUtils.getNowDate());
        return bizAfterSaleMapper.insertBizAfterSale(bizAfterSale);
    }

    /**
     * 修改售后
     * 
     * @param bizAfterSale 售后
     * @return 结果
     */
    @Override
    public int updateBizAfterSale(BizAfterSale bizAfterSale)
    {
        return bizAfterSaleMapper.updateBizAfterSale(bizAfterSale);
    }

    /**
     * 批量删除售后
     * 
     * @param ids 需要删除的售后主键
     * @return 结果
     */
    @Override
    public int deleteBizAfterSaleByIds(Long[] ids)
    {
        return bizAfterSaleMapper.deleteBizAfterSaleByIds(ids);
    }

    /**
     * 删除售后信息
     * 
     * @param id 售后主键
     * @return 结果
     */
    @Override
    public int deleteBizAfterSaleById(Long id)
    {
        return bizAfterSaleMapper.deleteBizAfterSaleById(id);
    }
}
