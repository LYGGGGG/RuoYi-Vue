package com.ruoyi.biz.controller;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.biz.domain.BizAfterSale;
import com.ruoyi.biz.service.IBizAfterSaleService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 售后Controller
 * 
 * @author ruoyi
 * @date 2026-03-22
 */
@RestController
@RequestMapping("/biz/sale")
public class BizAfterSaleController extends BaseController
{
    @Autowired
    private IBizAfterSaleService bizAfterSaleService;

    /**
     * 查询售后列表
     */
    @PreAuthorize("@ss.hasPermi('biz:sale:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizAfterSale bizAfterSale)
    {
        startPage();
        List<BizAfterSale> list = bizAfterSaleService.selectBizAfterSaleList(bizAfterSale);
        return getDataTable(list);
    }

    /**
     * 导出售后列表
     */
    @PreAuthorize("@ss.hasPermi('biz:sale:export')")
    @Log(title = "售后", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizAfterSale bizAfterSale)
    {
        List<BizAfterSale> list = bizAfterSaleService.selectBizAfterSaleList(bizAfterSale);
        ExcelUtil<BizAfterSale> util = new ExcelUtil<BizAfterSale>(BizAfterSale.class);
        util.exportExcel(response, list, "售后数据");
    }

    /**
     * 获取售后详细信息
     */
    @PreAuthorize("@ss.hasPermi('biz:sale:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(bizAfterSaleService.selectBizAfterSaleById(id));
    }

    /**
     * 新增售后
     */
    @PreAuthorize("@ss.hasPermi('biz:sale:add')")
    @Log(title = "售后", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizAfterSale bizAfterSale)
    {
        return toAjax(bizAfterSaleService.insertBizAfterSale(bizAfterSale));
    }

    /**
     * 修改售后
     */
    @PreAuthorize("@ss.hasPermi('biz:sale:edit')")
    @Log(title = "售后", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizAfterSale bizAfterSale)
    {
        return toAjax(bizAfterSaleService.updateBizAfterSale(bizAfterSale));
    }

    /**
     * 删除售后
     */
    @PreAuthorize("@ss.hasPermi('biz:sale:remove')")
    @Log(title = "售后", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(bizAfterSaleService.deleteBizAfterSaleByIds(ids));
    }
}
