package com.ruoyi.finance.domain;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 银行配置及解析规则对象 bank_info
 */
public class BankInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String bankName;
    private Integer headerRow;
    private Integer dataStartRow;
    private Integer dateCol;
    private String dateFormat;
    private Integer incomeCol;
    private Integer expenseCol;
    private Integer balanceCol;
    private Integer counterpartCol;
    private Integer summaryCol;
    private Integer remarkCol;
    private String amountFormat;
    private String emptyAmount;
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBankName() { return bankName; }
    public void setBankName(String bankName) { this.bankName = bankName; }

    public Integer getHeaderRow() { return headerRow; }
    public void setHeaderRow(Integer headerRow) { this.headerRow = headerRow; }

    public Integer getDataStartRow() { return dataStartRow; }
    public void setDataStartRow(Integer dataStartRow) { this.dataStartRow = dataStartRow; }

    public Integer getDateCol() { return dateCol; }
    public void setDateCol(Integer dateCol) { this.dateCol = dateCol; }

    public String getDateFormat() { return dateFormat; }
    public void setDateFormat(String dateFormat) { this.dateFormat = dateFormat; }

    public Integer getIncomeCol() { return incomeCol; }
    public void setIncomeCol(Integer incomeCol) { this.incomeCol = incomeCol; }

    public Integer getExpenseCol() { return expenseCol; }
    public void setExpenseCol(Integer expenseCol) { this.expenseCol = expenseCol; }

    public Integer getBalanceCol() { return balanceCol; }
    public void setBalanceCol(Integer balanceCol) { this.balanceCol = balanceCol; }

    public Integer getCounterpartCol() { return counterpartCol; }
    public void setCounterpartCol(Integer counterpartCol) { this.counterpartCol = counterpartCol; }

    public Integer getSummaryCol() { return summaryCol; }
    public void setSummaryCol(Integer summaryCol) { this.summaryCol = summaryCol; }

    public Integer getRemarkCol() { return remarkCol; }
    public void setRemarkCol(Integer remarkCol) { this.remarkCol = remarkCol; }

    public String getAmountFormat() { return amountFormat; }
    public void setAmountFormat(String amountFormat) { this.amountFormat = amountFormat; }

    public String getEmptyAmount() { return emptyAmount; }
    public void setEmptyAmount(String emptyAmount) { this.emptyAmount = emptyAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
