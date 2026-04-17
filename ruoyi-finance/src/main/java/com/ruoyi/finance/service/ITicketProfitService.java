package com.ruoyi.finance.service;

import java.util.List;
import com.ruoyi.finance.domain.TicketProfit;
/**
 * 票款利润表Service接口
 *
 * @author ruoyi
 * @date 2026-02-25
 */
public interface ITicketProfitService {

    /**
     * 查询票款利润表列表
     *
     * @param ticketProfit 票款利润表
     * @return 票款利润表集合
     */
    public List<TicketProfit> selectTicketProfitList(TicketProfit
                                                             ticketProfit);

    /**
     * 新增票款利润表
     *
     * @param ticketProfit 票款利润表
     * @return 结果
     */
    public int insertTicketProfit(TicketProfit ticketProfit);

    /**
     * 批量新增票款利润表
     *
     * @param ticketProfitList 票款利润表列表
     * @return 结果
     */
    public int batchInsertTicketProfit(List<TicketProfit> ticketProfitList);

    /**
     * 修改票款利润表
     *
     * @param ticketProfit 票款利润表
     * @return 结果
     */
    public int updateTicketProfit(TicketProfit ticketProfit);

    /**
     * 批量删除票款利润表
     *
     * @param orderNums 需要删除的票款利润表订单号集合
     * @return 结果
     */
    public int deleteTicketProfitByOrderNums(String[] orderNums);

    /**
     * 清洗数据：删除不符合条件的记录
     *
     * @return 删除的记录数
     */
    public int cleanTicketProfitData();

}
