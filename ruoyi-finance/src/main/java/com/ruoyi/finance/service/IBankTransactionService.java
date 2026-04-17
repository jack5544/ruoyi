package com.ruoyi.finance.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.finance.domain.BankTransaction;

public interface IBankTransactionService {
    List<BankTransaction> selectBankTransactionList(BankTransaction bankTransaction);
    int batchInsertBankTransaction(List<BankTransaction> list);
    List<Map<String, Object>> selectDailySummary(Long bankId, String startDate, String endDate, String summary);
    List<Map<String, Object>> selectWeeklySummary(Long bankId, String startDate, String endDate, String summary);
    List<BankTransaction> selectTransactionDetail(Long bankId, String transDate);

    /** 按摘要关键字查某日期范围的收支汇总 */
    Map<String, Object> selectSummaryByKeyword(Long bankId, String startDate, String endDate, String summary);

    /**
     * 通用Excel解析：根据bankId查出解析规则，动态读取Excel
     */
    List<BankTransaction> parseBankStatement(String filePath, Long bankId, String uploadBatch) throws Exception;

    /**
     * 根据上传批次删除流水数据
     */
    int deleteBankTransactionByBatch(String uploadBatch);
}
