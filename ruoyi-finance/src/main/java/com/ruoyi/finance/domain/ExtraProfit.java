package com.ruoyi.finance.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 辅营利润表对象 extra_profit
 *
 * @author ruoyi
 * @date 2026-02-25
 */
public class ExtraProfit extends BaseEntity{

    private static final long serialVersionUID = 1L;

    /** 订单类型 */
    @Excel(name = "订单类型")
    private String orderType;

    /** 支付时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "支付时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date paymentTime;

    /** 平台 */
    @Excel(name = "平台")
    private String platform;

    /** 订单号 */
    @Excel(name = "订单号")
    private String orderNum;

    /** 辅营单号 */
    @Excel(name = "辅营单号")
    private String ancillaryOrderNum;

    /** 类型 */
    @Excel(name = "类型")
    private String type;

    /** 平台应收 */
    @Excel(name = "平台应收")
    private BigDecimal platformReceivable;

    /** 平台应收CNY */
    @Excel(name = "平台应收CNY")
    private BigDecimal platformReceivableCny;

    /** 原始金额 */
    @Excel(name = "原始金额")
    private BigDecimal originalAmount;

    /** 原始币种 */
    @Excel(name = "原始币种")
    private String originalCurrency;

    /** CNY应收 */
    @Excel(name = "CNY应收")
    private BigDecimal cnyReceivable;

    /** 票号 */
    @Excel(name = "票号")
    private String ticketNum;

    /** 航司 */
    @Excel(name = "航司")
    private String airline;

    /** 起飞时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "起飞时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date departureTime;

    /** 调价类型 */
    @Excel(name = "调价类型")
    private String priceAdjustmentType;

    /** 业务类型 */
    @Excel(name = "业务类型")
    private String businessType;

    /** 乘客姓名 */
    @Excel(name = "乘客姓名")
    private String passengerName;

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public Date getPaymentTime() {
        return paymentTime;
    }

    public void setPaymentTime(Date paymentTime) {
        this.paymentTime = paymentTime;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getOrderNum() {
        return orderNum;
    }

    public void setOrderNum(String orderNum) {
        this.orderNum = orderNum;
    }

    public String getAncillaryOrderNum() {
        return ancillaryOrderNum;
    }

    public void setAncillaryOrderNum(String ancillaryOrderNum) {
        this.ancillaryOrderNum = ancillaryOrderNum;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getPlatformReceivable() {
        return platformReceivable;
    }

    public void setPlatformReceivable(BigDecimal platformReceivable) {
        this.platformReceivable = platformReceivable;
    }

    public BigDecimal getPlatformReceivableCny() {
        return platformReceivableCny;
    }

    public void setPlatformReceivableCny(BigDecimal platformReceivableCny) {
        this.platformReceivableCny = platformReceivableCny;
    }

    public BigDecimal getOriginalAmount() {
        return originalAmount;
    }

    public void setOriginalAmount(BigDecimal originalAmount) {
        this.originalAmount = originalAmount;
    }

    public String getOriginalCurrency() {
        return originalCurrency;
    }

    public void setOriginalCurrency(String originalCurrency) {
        this.originalCurrency = originalCurrency;
    }

    public BigDecimal getCnyReceivable() {
        return cnyReceivable;
    }

    public void setCnyReceivable(BigDecimal cnyReceivable) {
        this.cnyReceivable = cnyReceivable;
    }

    public String getTicketNum() {
        return ticketNum;
    }

    public void setTicketNum(String ticketNum) {
        this.ticketNum = ticketNum;
    }

    public String getAirline() {
        return airline;
    }

    public void setAirline(String airline) {
        this.airline = airline;
    }

    public Date getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }

    public String getPriceAdjustmentType() {
        return priceAdjustmentType;
    }

    public void setPriceAdjustmentType(String priceAdjustmentType) {
        this.priceAdjustmentType = priceAdjustmentType;
    }

    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    @Override
    public String toString() {
        return "ExtraProfit{" +
                "orderType='" + orderType + '\'' +
                ", paymentTime=" + paymentTime +
                ", platform='" + platform + '\'' +
                ", orderNum='" + orderNum + '\'' +
                ", ancillaryOrderNum='" + ancillaryOrderNum + '\'' +
                ", type='" + type + '\'' +
                ", platformReceivable=" + platformReceivable +
                ", platformReceivableCny=" + platformReceivableCny +
                ", originalAmount=" + originalAmount +
                ", originalCurrency='" + originalCurrency + '\'' +
                ", cnyReceivable=" + cnyReceivable +
                ", ticketNum='" + ticketNum + '\'' +
                ", airline='" + airline + '\'' +
                ", departureTime=" + departureTime +
                ", priceAdjustmentType='" + priceAdjustmentType + '\'' +
                ", businessType='" + businessType + '\'' +
                ", passengerName='" + passengerName + '\'' +
                '}';
    }
}
