package com.ruoyi.finance.mapper;

import java.util.List;
import com.ruoyi.finance.domain.TicketProfit;

/**
 * 票款利润表Mapper接口
 *
 * @author ruoyi
 * @date 2026-02-25
 */
public interface TicketProfitMapper {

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
     * @param orderNums 需要删除的数据订单号集合
     * @return 结果
     */
    public int deleteTicketProfitByOrderNums(String[] orderNums);

    /**
     * 清洗数据：删除不符合条件的记录
     * 删除条件：type IN ('改签', '二次行李', '选座-售后', '平台收取佣金')
     OR original_amount = 0
     *
     * @return 删除的记录数
     */
    public int cleanTicketProfitData();
}
