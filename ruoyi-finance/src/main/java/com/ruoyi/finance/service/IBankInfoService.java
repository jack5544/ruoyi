package com.ruoyi.finance.service;

import java.util.List;
import com.ruoyi.finance.domain.BankInfo;

public interface IBankInfoService {
    BankInfo selectBankInfoById(Long id);
    List<BankInfo> selectBankInfoList(BankInfo bankInfo);
    int insertBankInfo(BankInfo bankInfo);
    int updateBankInfo(BankInfo bankInfo);
    int deleteBankInfoByIds(Long[] ids);
}
