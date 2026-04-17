package com.ruoyi.finance.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 票款利润表对象 ticket_profit
 *
 * @author ruoyi
 * @date 2026-02-25
 */
public class TicketProfit extends BaseEntity{

    private static final long serialVersionUID = 1L;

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

    /** X产品订单号 */
    @Excel(name = "X产品订单号")
    private String xProductOrderNum;

    /** 儿童订单号 */
    @Excel(name = "儿童订单号")
    private String childOrderNum;

    /** 婴儿订单号 */
    @Excel(name = "婴儿订单号")
    private String infantOrderNum;

    /** 类型 */
    @Excel(name = "类型")
    private String type;

    /** 展示价格 */
    @Excel(name = "展示价格")
    private BigDecimal displayPrice;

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

    /** 乘客姓名 */
    @Excel(name = "乘客姓名")
    private String passengerName;

    /** 航班号 */
    @Excel(name = "航班号")
    private String flightNum;

    /** 调价类型 */
    @Excel(name = "调价类型")
    private String priceAdjustType;

    /** 调价明细 */
    @Excel(name = "调价详情")
    private String priceAdjustDetail;

    /** 行程类型 */
    @Excel(name = "行程类型")
    private String tripType;

    /** 含行李 */
    @Excel(name = "包含行李")
    private String includeBaggage;

    /** 儿童数量 */
    @Excel(name = "儿童数量")
    private Integer childQuantity;

    /** 去程产品 */
    @Excel(name = "去程运营产品")
    private String outboundProduct;

    /** 回程产品 */
    @Excel(name = "回程运营产品")
    private String returnProduct;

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

    public String getxProductOrderNum() {
        return xProductOrderNum;
    }

    public void setxProductOrderNum(String xProductOrderNum) {
        this.xProductOrderNum = xProductOrderNum;
    }

    public String getChildOrderNum() {
        return childOrderNum;
    }

    public void setChildOrderNum(String childOrderNum) {
        this.childOrderNum = childOrderNum;
    }

    public String getInfantOrderNum() {
        return infantOrderNum;
    }

    public void setInfantOrderNum(String infantOrderNum) {
        this.infantOrderNum = infantOrderNum;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getDisplayPrice() {
        return displayPrice;
    }

    public void setDisplayPrice(BigDecimal displayPrice) {
        this.displayPrice = displayPrice;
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

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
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

    public String getPriceAdjustDetail() {
        return priceAdjustDetail;
    }

    public void setPriceAdjustDetail(String priceAdjustDetail) {
        this.priceAdjustDetail = priceAdjustDetail;
    }

    public String getTripType() {
        return tripType;
    }

    public void setTripType(String tripType) {
        this.tripType = tripType;
    }

    public String getIncludeBaggage() {
        return includeBaggage;
    }

    public void setIncludeBaggage(String includeBaggage) {
        this.includeBaggage = includeBaggage;
    }

    public Integer getChildQuantity() {
        return childQuantity;
    }

    public void setChildQuantity(Integer childQuantity) {
        this.childQuantity = childQuantity;
    }

    public String getOutboundProduct() {
        return outboundProduct;
    }

    public void setOutboundProduct(String outboundProduct) {
        this.outboundProduct = outboundProduct;
    }

    public String getReturnProduct() {
        return returnProduct;
    }

    public void setReturnProduct(String returnProduct) {
        this.returnProduct = returnProduct;
    }

    @Override
    public String toString() {
        return "TicketProfit{" +
                "transactionTime=" + transactionTime +
                ", platform='" + platform + '\'' +
                ", orderNum='" + orderNum + '\'' +
                ", xProductOrderNum='" + xProductOrderNum + '\'' +
                ", childOrderNum='" + childOrderNum + '\'' +
                ", infantOrderNum='" + infantOrderNum + '\'' +
                ", type='" + type + '\'' +
                ", displayPrice=" + displayPrice +
                ", originalAmount=" + originalAmount +
                ", originalCurrency='" + originalCurrency + '\'' +
                ", cnyReceivable=" + cnyReceivable +
                ", ticketNum='" + ticketNum + '\'' +
                ", airline='" + airline + '\'' +
                ", passengerName='" + passengerName + '\'' +
                ", flightNum='" + flightNum + '\'' +
                ", priceAdjustType='" + priceAdjustType + '\'' +
                ", priceAdjustDetail='" + priceAdjustDetail + '\'' +
                ", tripType='" + tripType + '\'' +
                ", includeBaggage='" + includeBaggage + '\'' +
                ", childQuantity=" + childQuantity +
                ", outboundProduct='" + outboundProduct + '\'' +
                ", returnProduct='" + returnProduct + '\'' +
                '}';
    }
}
