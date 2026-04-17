package com.ruoyi.finance.service.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.ruoyi.finance.domain.BankInfo;
import com.ruoyi.finance.domain.BankTransaction;
import com.ruoyi.finance.mapper.BankInfoMapper;
import com.ruoyi.finance.mapper.BankTransactionMapper;
import com.ruoyi.finance.service.IBankTransactionService;
import org.apache.poi.ss.usermodel.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BankTransactionServiceImpl implements IBankTransactionService {

    private static final Logger logger = LoggerFactory.getLogger(BankTransactionServiceImpl.class);

    @Autowired
    private BankTransactionMapper bankTransactionMapper;

    @Autowired
    private BankInfoMapper bankInfoMapper;

    @Override
    public List<BankTransaction> selectBankTransactionList(BankTransaction bankTransaction) {
        return bankTransactionMapper.selectBankTransactionList(bankTransaction);
    }

    @Override
    public int batchInsertBankTransaction(List<BankTransaction> list) {
        return bankTransactionMapper.batchInsertBankTransaction(list);
    }

    @Override
    public List<Map<String, Object>> selectDailySummary(Long bankId, String startDate, String endDate, String summary) {
        return bankTransactionMapper.selectDailySummary(bankId, startDate, endDate, summary);
    }

    @Override
    public List<Map<String, Object>> selectWeeklySummary(Long bankId, String startDate, String endDate, String summary) {
        return bankTransactionMapper.selectWeeklySummary(bankId, startDate, endDate, summary);
    }

    @Override
    public List<BankTransaction> selectTransactionDetail(Long bankId, String transDate) {
        return bankTransactionMapper.selectTransactionDetail(bankId, transDate);
    }

    @Override
    public Map<String, Object> selectSummaryByKeyword(Long bankId, String startDate, String endDate, String summary) {
        return bankTransactionMapper.selectSummaryByKeyword(bankId, startDate, endDate, summary);
    }

    @Override
    public int deleteBankTransactionByBatch(String uploadBatch) {
        return bankTransactionMapper.deleteBankTransactionByBatch(uploadBatch);
    }

    @Override
    public List<BankTransaction> parseBankStatement(String filePath, Long bankId, String uploadBatch) throws Exception {
        // 1. 查询银行解析规则
        BankInfo rule = bankInfoMapper.selectBankInfoById(bankId);
        if (rule == null) {
            throw new RuntimeException("银行配置不存在，bankId=" + bankId);
        }

        // 2. 打开Excel（兼容.xls和.xlsx）
        File file = new File(filePath);
        InputStream is = new FileInputStream(file);
        Workbook workbook = WorkbookFactory.create(is);
        Sheet sheet = workbook.getSheetAt(0);

        // 3. 准备日期解析器
        SimpleDateFormat sdf = new SimpleDateFormat(rule.getDateFormat());

        // 4. 遍历数据行
        List<BankTransaction> list = new ArrayList<>();
        for (int i = rule.getDataStartRow(); i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            if (row == null) continue;

            BankTransaction tx = new BankTransaction();
            tx.setBankId(bankId);
            tx.setUploadBatch(uploadBatch);

            // 解析日期
            Date transDate = parseDateCell(row.getCell(rule.getDateCol()), sdf);
            if (transDate == null) continue; // 跳过无日期的行（可能是空行或尾部）
            tx.setTransDate(transDate);

            // 解析收入/支出
            tx.setIncome(rule.getIncomeCol() != null
                    ? parseAmountCell(row.getCell(rule.getIncomeCol()), rule) : BigDecimal.ZERO);
            tx.setExpense(rule.getExpenseCol() != null
                    ? parseAmountCell(row.getCell(rule.getExpenseCol()), rule) : BigDecimal.ZERO);

            // 解析余额
            if (rule.getBalanceCol() != null) {
                tx.setBalance(parseAmountCell(row.getCell(rule.getBalanceCol()), rule));
            }

            // 解析对方户名
            if (rule.getCounterpartCol() != null) {
                tx.setCounterpart(getCellStringValue(row.getCell(rule.getCounterpartCol())));
            }

            // 解析摘要
            if (rule.getSummaryCol() != null) {
                tx.setSummary(getCellStringValue(row.getCell(rule.getSummaryCol())));
            }

            list.add(tx);
        }

        workbook.close();
        is.close();

        logger.info("银行流水解析完成，bankId={}, 共{}条记录", bankId, list.size());
        return list;
    }

    /**
     * 解析金额单元格
     */
    private BigDecimal parseAmountCell(Cell cell, BankInfo rule) {
        if (cell == null) return BigDecimal.ZERO;

        String value;
        if (cell.getCellType() == CellType.NUMERIC) {
            return BigDecimal.valueOf(cell.getNumericCellValue());
        } else if (cell.getCellType() == CellType.STRING) {
            value = cell.getStringCellValue().trim();
        } else {
            return BigDecimal.ZERO;
        }

        // 检查空金额表示
        if (value.isEmpty()) return BigDecimal.ZERO;
        if (rule.getEmptyAmount() != null && value.equals(rule.getEmptyAmount().trim())) {
            return BigDecimal.ZERO;
        }

        // 去除千分位逗号
        if ("comma".equals(rule.getAmountFormat())) {
            value = value.replace(",", "");
        }

        try {
            return new BigDecimal(value);
        } catch (NumberFormatException e) {
            logger.warn("金额解析失败: '{}'", value);
            return BigDecimal.ZERO;
        }
    }

    /**
     * 解析日期单元格
     */
    private Date parseDateCell(Cell cell, SimpleDateFormat sdf) {
        if (cell == null) return null;

        try {
            if (cell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(cell)) {
                return cell.getDateCellValue();
            } else if (cell.getCellType() == CellType.STRING) {
                String dateStr = cell.getStringCellValue().trim();
                if (dateStr.isEmpty()) return null;
                // 如果日期字符串包含时间部分但格式只有日期，截取日期部分
                if (dateStr.length() > sdf.toPattern().length() && !sdf.toPattern().contains("HH")) {
                    dateStr = dateStr.substring(0, sdf.toPattern().length());
                }
                return sdf.parse(dateStr);
            }
        } catch (Exception e) {
            logger.warn("日期解析失败: '{}'", cell);
        }
        return null;
    }

    /**
     * 获取单元格字符串值
     */
    private String getCellStringValue(Cell cell) {
        if (cell == null) return null;
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                }
                return String.valueOf((long) cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            default:
                return null;
        }
    }
}
