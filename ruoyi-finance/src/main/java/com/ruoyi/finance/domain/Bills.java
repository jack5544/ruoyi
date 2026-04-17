package com.ruoyi.finance.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 账单表对象 bills
 *
 * @author ruoyi
 * @date 2026-02-25
 */
public class Bills extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 订单号 */
    @Excel(name = "OrderNo")
    private String orderNo;

    /** 平台订单号 */
    @Excel(name = "platformOrderNo")
    private String platformOrderNo;

    /** 买家 */
    @Excel(name = "buyer")
    private String buyer;

    /** 支付类型 */
    @Excel(name = "Payment Type")
    private String paymentType;

    /** 币种 */
    @Excel(name = "Currency")
    private String currency;

    /** 金额 */
    @Excel(name = "Amount")
    private BigDecimal amount;

    /** 存款账户 */
    @Excel(name = "Deposit Account")
    private BigDecimal depositAccount;

    /** 信用额度 */
    @Excel(name = "Credit Limit")
    private BigDecimal creditLimit;

    /** 信用账户 */
    @Excel(name = "Credit Account")
    private BigDecimal creditAccount;

    /** 现金账户 */
    @Excel(name = "Cash Account")
    private BigDecimal cashAccount;

    /** 临时信用账户 */
    @Excel(name = "Temp Credit Account")
    private BigDecimal tempCreditAccount;

    /** 提现额度 */
    @Excel(name = "Cash Withdrawal Limit")
    private BigDecimal cashWithdrawalLimit;

    /** 可用余额 */
    @Excel(name = "Available Balance")
    private BigDecimal availableBalance;

    /** 交易时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "Time", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date transactionTime;

    /** 状态（用于标记一进一出等） */

    private String status;

    /** 航司（后续匹配填充） */
    private String airline;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getPlatformOrderNo() {
        return platformOrderNo;
    }

    public void setPlatformOrderNo(String platformOrderNo) {
        this.platformOrderNo = platformOrderNo;
    }

    public String getBuyer() {
        return buyer;
    }

    public void setBuyer(String buyer) {
        this.buyer = buyer;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getDepositAccount() {
        return depositAccount;
    }

    public void setDepositAccount(BigDecimal depositAccount) {
        this.depositAccount = depositAccount;
    }

    public BigDecimal getCreditLimit() {
        return creditLimit;
    }

    public void setCreditLimit(BigDecimal creditLimit) {
        this.creditLimit = creditLimit;
    }

    public BigDecimal getCreditAccount() {
        return creditAccount;
    }

    public void setCreditAccount(BigDecimal creditAccount) {
        this.creditAccount = creditAccount;
    }

    public BigDecimal getCashAccount() {
        return cashAccount;
    }

    public void setCashAccount(BigDecimal cashAccount) {
        this.cashAccount = cashAccount;
    }

    public BigDecimal getTempCreditAccount() {
        return tempCreditAccount;
    }

    public void setTempCreditAccount(BigDecimal tempCreditAccount) {
        this.tempCreditAccount = tempCreditAccount;
    }

    public BigDecimal getCashWithdrawalLimit() {
        return cashWithdrawalLimit;
    }

    public void setCashWithdrawalLimit(BigDecimal cashWithdrawalLimit) {
        this.cashWithdrawalLimit = cashWithdrawalLimit;
    }

    public BigDecimal getAvailableBalance() {
        return availableBalance;
    }

    public void setAvailableBalance(BigDecimal availableBalance) {
        this.availableBalance = availableBalance;
    }

    public Date getTransactionTime() {
        return transactionTime;
    }

    public void setTransactionTime(Date transactionTime) {
        this.transactionTime = transactionTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Bills{" +
                "id=" + id +
                ", orderNo='" + orderNo + '\'' +
                ", platformOrderNo='" + platformOrderNo + '\'' +
                ", buyer='" + buyer + '\'' +
                ", paymentType='" + paymentType + '\'' +
                ", currency='" + currency + '\'' +
                ", amount=" + amount +
                ", depositAccount=" + depositAccount +
                ", creditLimit=" + creditLimit +
                ", creditAccount=" + creditAccount +
                ", cashAccount=" + cashAccount +
                ", tempCreditAccount=" + tempCreditAccount +
                ", cashWithdrawalLimit=" + cashWithdrawalLimit +
                ", availableBalance=" + availableBalance +
                ", transactionTime=" + transactionTime +
                ", status='" + status + '\'' +
                '}';
    }
}
