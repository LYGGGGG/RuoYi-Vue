package com.ruoyi.biz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.biz.mapper.BizSupplierMapper;
import com.ruoyi.biz.domain.BizSupplier;
import com.ruoyi.biz.service.IBizSupplierService;

/**
 * 供应商Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-22
 */
@Service
public class BizSupplierServiceImpl implements IBizSupplierService 
{
    @Autowired
    private BizSupplierMapper bizSupplierMapper;

    /**
     * 查询供应商
     * 
     * @param id 供应商主键
     * @return 供应商
     */
    @Override
    public BizSupplier selectBizSupplierById(Long id)
    {
        return bizSupplierMapper.selectBizSupplierById(id);
    }

    /**
     * 查询供应商列表
     * 
     * @param bizSupplier 供应商
     * @return 供应商
     */
    @Override
    public List<BizSupplier> selectBizSupplierList(BizSupplier bizSupplier)
    {
        return bizSupplierMapper.selectBizSupplierList(bizSupplier);
    }

    /**
     * 新增供应商
     * 
     * @param bizSupplier 供应商
     * @return 结果
     */
    @Override
    public int insertBizSupplier(BizSupplier bizSupplier)
    {
        bizSupplier.setCreateTime(DateUtils.getNowDate());
        return bizSupplierMapper.insertBizSupplier(bizSupplier);
    }

    /**
     * 修改供应商
     * 
     * @param bizSupplier 供应商
     * @return 结果
     */
    @Override
    public int updateBizSupplier(BizSupplier bizSupplier)
    {
        return bizSupplierMapper.updateBizSupplier(bizSupplier);
    }

    /**
     * 批量删除供应商
     * 
     * @param ids 需要删除的供应商主键
     * @return 结果
     */
    @Override
    public int deleteBizSupplierByIds(Long[] ids)
    {
        return bizSupplierMapper.deleteBizSupplierByIds(ids);
    }

    /**
     * 删除供应商信息
     * 
     * @param id 供应商主键
     * @return 结果
     */
    @Override
    public int deleteBizSupplierById(Long id)
    {
        return bizSupplierMapper.deleteBizSupplierById(id);
    }
}
