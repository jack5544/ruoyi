package com.ruoyi.finance.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 改签利润表对象 flight_change
 *
 * @author ruoyi
 * @date 2026-02-25
 */
public class FlightChange extends BaseEntity{

    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long id;

    /** 交易时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "生单时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date transactionTime;

    /** 平台 */
    @Excel(name = "平台")
    private String platform;

    /** 订单号 */
    @Excel(name = "订单号")
    private String orderNum;

    /** 改签订单号 */
    @Excel(name = "改签订单号")
    private String rebookingOrderNum;

    /** 类型 */
    @Excel(name = "类型")
    private String type;

    /** 平台应收 */
    @Excel(name = "平台应收")
    private BigDecimal platformReceivable;

    /** 平台应收CNY */
    @Excel(name = "平台应收CNY")
    private BigDecimal platformReceivableCny;

    /** 原始金额(账单) */
    @Excel(name = "原始金额(账单)")
    private BigDecimal originalAmountBill;

    /** 原始币种(账单) */
    @Excel(name = "原始币种(账单)")
    private String originalCurrencyBill;

    /** CNY应收(账单) */
    @Excel(name = "CNY应收(账单)")
    private BigDecimal cnyReceivableBill;

    /** 票号 */
    @Excel(name = "票号")
    private String ticketNum;

    /** 航司 */
    @Excel(name = "航司")
    private String airline;

    /** 起飞时间 */
    @Excel(name = "起飞时间")
    private String departureTime;

    /** 航班号 */
    @Excel(name = "航班号")
    private String flightNum;

    /** 调价类型 */
    @Excel(name = "调价类型")
    private String priceAdjustType;

    /** 业务类型 */
    @Excel(name = "业务类型")
    private String businessType;

    /** 乘客姓名 */
    @Excel(name = "乘客姓名")
    private String passengerName;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getTransactionTime() {
        return transactionTime;
    }

    public void setTransactionTime(Date transactionTime) {
        this.transactionTime = transactionTime;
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

    public String getRebookingOrderNum() {
        return rebookingOrderNum;
    }

    public void setRebookingOrderNum(String rebookingOrderNum) {
        this.rebookingOrderNum = rebookingOrderNum;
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

    public BigDecimal getOriginalAmountBill() {
        return originalAmountBill;
    }

    public void setOriginalAmountBill(BigDecimal originalAmountBill) {
        this.originalAmountBill = originalAmountBill;
    }

    public String getOriginalCurrencyBill() {
        return originalCurrencyBill;
    }

    public void setOriginalCurrencyBill(String originalCurrencyBill) {
        this.originalCurrencyBill = originalCurrencyBill;
    }

    public BigDecimal getCnyReceivableBill() {
        return cnyReceivableBill;
    }

    public void setCnyReceivableBill(BigDecimal cnyReceivableBill) {
        this.cnyReceivableBill = cnyReceivableBill;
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

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getFlightNum() {
        return flightNum;
    }

    public void setFlightNum(String flightNum) {
        this.flightNum = flightNum;
    }

    public String getPriceAdjustType() {
        return priceAdjustType;
    }

    public void setPriceAdjustType(String priceAdjustType) {
        this.priceAdjustType = priceAdjustType;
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
        return "FlightChange{" +
                "id=" + id +
                ", transactionTime=" + transactionTime +
                ", platform='" + platform + '\'' +
                ", orderNum='" + orderNum + '\'' +
                ", rebookingOrderNum='" + rebookingOrderNum + '\'' +
                ", type='" + type + '\'' +
                ", platformReceivable=" + platformReceivable +
                ", platformReceivableCny=" + platformReceivableCny +
                ", originalAmountBill=" + originalAmountBill +
                ", originalCurrencyBill='" + originalCurrencyBill + '\'' +
                ", cnyReceivableBill=" + cnyReceivableBill +
                ", ticketNum='" + ticketNum + '\'' +
                ", airline='" + airline + '\'' +
                ", departureTime='" + departureTime + '\'' +
                ", flightNum='" + flightNum + '\'' +
                ", priceAdjustType='" + priceAdjustType + '\'' +
                ", businessType='" + businessType + '\'' +
                ", passengerName='" + passengerName + '\'' +
                '}';
    }
}
