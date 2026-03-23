package com.ruoyi.biz.service;

import java.util.List;
import com.ruoyi.biz.domain.BizSupplier;

/**
 * 供应商Service接口
 * 
 * @author ruoyi
 * @date 2026-03-22
 */
public interface IBizSupplierService 
{
    /**
     * 查询供应商
     * 
     * @param id 供应商主键
     * @return 供应商
     */
    public BizSupplier selectBizSupplierById(Long id);

    /**
     * 查询供应商列表
     * 
     * @param bizSupplier 供应商
     * @return 供应商集合
     */
    public List<BizSupplier> selectBizSupplierList(BizSupplier bizSupplier);

    /**
     * 新增供应商
     * 
     * @param bizSupplier 供应商
     * @return 结果
     */
    public int insertBizSupplier(BizSupplier bizSupplier);

    /**
     * 修改供应商
     * 
     * @param bizSupplier 供应商
     * @return 结果
     */
    public int updateBizSupplier(BizSupplier bizSupplier);

    /**
     * 批量删除供应商
     * 
     * @param ids 需要删除的供应商主键集合
     * @return 结果
     */
    public int deleteBizSupplierByIds(Long[] ids);

    /**
     * 删除供应商信息
     * 
     * @param id 供应商主键
     * @return 结果
     */
    public int deleteBizSupplierById(Long id);
}
