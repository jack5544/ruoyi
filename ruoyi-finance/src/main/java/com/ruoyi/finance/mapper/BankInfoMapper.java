package com.ruoyi.finance.mapper;

import java.util.List;
import com.ruoyi.finance.domain.BankInfo;

public interface BankInfoMapper {
    BankInfo selectBankInfoById(Long id);
    List<BankInfo> selectBankInfoList(BankInfo bankInfo);
    int insertBankInfo(BankInfo bankInfo);
    int updateBankInfo(BankInfo bankInfo);
    int deleteBankInfoById(Long id);
    int deleteBankInfoByIds(Long[] ids);
}
