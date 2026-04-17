package com.ruoyi.finance.controller;

import java.util.List;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.finance.domain.BankInfo;
import com.ruoyi.finance.service.IBankInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 银行配置Controller
 */
@RestController
@RequestMapping("/fund/bankInfo")
public class BankInfoController extends BaseController {

    @Autowired
    private IBankInfoService bankInfoService;

    /** 分页查询银行列表 */
    @GetMapping("/list")
    public TableDataInfo list(BankInfo bankInfo) {
        startPage();
        List<BankInfo> list = bankInfoService.selectBankInfoList(bankInfo);
        return getDataTable(list);
    }

    /** 查询单个银行 */
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable Long id) {
        return AjaxResult.success(bankInfoService.selectBankInfoById(id));
    }

    /** 新增银行 */
    @PostMapping
    public AjaxResult add(@RequestBody BankInfo bankInfo) {
        return toAjax(bankInfoService.insertBankInfo(bankInfo));
    }

    /** 修改银行 */
    @PutMapping
    public AjaxResult edit(@RequestBody BankInfo bankInfo) {
        return toAjax(bankInfoService.updateBankInfo(bankInfo));
    }

    /** 删除银行 */
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bankInfoService.deleteBankInfoByIds(ids));
    }

    /** 下拉选择列表（不分页） */
    @GetMapping("/selectList")
    public AjaxResult selectList() {
        BankInfo query = new BankInfo();
        query.setStatus("0");
        return AjaxResult.success(bankInfoService.selectBankInfoList(query));
    }
}
