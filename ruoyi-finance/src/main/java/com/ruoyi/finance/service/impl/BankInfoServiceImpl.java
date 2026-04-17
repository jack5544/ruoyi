package com.ruoyi.finance.service.impl;

import java.util.List;
import com.ruoyi.finance.domain.BankInfo;
import com.ruoyi.finance.mapper.BankInfoMapper;
import com.ruoyi.finance.service.IBankInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BankInfoServiceImpl implements IBankInfoService {

    @Autowired
    private BankInfoMapper bankInfoMapper;

    @Override
    public BankInfo selectBankInfoById(Long id) {
        return bankInfoMapper.selectBankInfoById(id);
    }

    @Override
    public List<BankInfo> selectBankInfoList(BankInfo bankInfo) {
        return bankInfoMapper.selectBankInfoList(bankInfo);
    }

    @Override
    public int insertBankInfo(BankInfo bankInfo) {
        return bankInfoMapper.insertBankInfo(bankInfo);
    }

    @Override
    public int updateBankInfo(BankInfo bankInfo) {
        return bankInfoMapper.updateBankInfo(bankInfo);
    }

    @Override
    public int deleteBankInfoByIds(Long[] ids) {
        return bankInfoMapper.deleteBankInfoByIds(ids);
    }
}
