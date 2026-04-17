package com.ruoyi.finance.mapper;

import java.util.List;
import java.util.Map;
import com.ruoyi.finance.domain.BankTransaction;
import org.apache.ibatis.annotations.Param;

public interface BankTransactionMapper {
    BankTransaction selectBankTransactionById(Long id);
    List<BankTransaction> selectBankTransactionList(BankTransaction bankTransaction);
    int batchInsertBankTransaction(List<BankTransaction> list);
    int deleteBankTransactionByBatch(String uploadBatch);

    List<Map<String, Object>> selectDailySummary(@Param("bankId") Long bankId,
                                                  @Param("startDate") String startDate,
                                                  @Param("endDate") String endDate,
                                                  @Param("summary") String summary);

    List<Map<String, Object>> selectWeeklySummary(@Param("bankId") Long bankId,
                                                   @Param("startDate") String startDate,
                                                   @Param("endDate") String endDate,
                                                   @Param("summary") String summary);

    List<BankTransaction> selectTransactionDetail(@Param("bankId") Long bankId,
                                                   @Param("transDate") String transDate);

    /** 按摘要关键字查某日期范围的收支汇总 */
    Map<String, Object> selectSummaryByKeyword(@Param("bankId") Long bankId,
                                                @Param("startDate") String startDate,
                                                @Param("endDate") String endDate,
                                                @Param("summary") String summary);
}
