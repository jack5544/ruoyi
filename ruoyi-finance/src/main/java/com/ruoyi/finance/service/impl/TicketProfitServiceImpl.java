package com.ruoyi.finance.service.impl;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.finance.mapper.TicketProfitMapper;
import com.ruoyi.finance.domain.TicketProfit;
import com.ruoyi.finance.service.ITicketProfitService;
/**
 * 票款利润表Service业务层处理
 *
 * @author ruoyi
 * @date 2026-02-25
 */
@Service
public class TicketProfitServiceImpl implements ITicketProfitService{

    @Autowired
    private TicketProfitMapper ticketProfitMapper;

    /**
     * 查询票款利润表列表
     *
     * @param ticketProfit 票款利润表
     * @return 票款利润表
     */
    @Override
    public List<TicketProfit> selectTicketProfitList(TicketProfit
                                                             ticketProfit)
    {
        return ticketProfitMapper.selectTicketProfitList(ticketProfit);
    }

    /**
     * 新增票款利润表
     *
     * @param ticketProfit 票款利润表
     * @return 结果
     */
    @Override
    public int insertTicketProfit(TicketProfit ticketProfit)
    {
        return ticketProfitMapper.insertTicketProfit(ticketProfit);
    }

    /**
     * 批量新增票款利润表
     *
     * @param ticketProfitList 票款利润表列表
     * @return 结果
     */
    @Override
    public int batchInsertTicketProfit(List<TicketProfit> ticketProfitList)
    {
        return ticketProfitMapper.batchInsertTicketProfit(ticketProfitList);
    }

    /**
     * 修改票款利润表
     *
     * @param ticketProfit 票款利润表
     * @return 结果
     */
    @Override
    public int updateTicketProfit(TicketProfit ticketProfit)
    {
        return ticketProfitMapper.updateTicketProfit(ticketProfit);
    }

    /**
     * 批量删除票款利润表
     *
     * @param orderNums 需要删除的票款利润表订单号
     * @return 结果
     */
    @Override
    public int deleteTicketProfitByOrderNums(String[] orderNums)
    {
        return ticketProfitMapper.deleteTicketProfitByOrderNums(orderNums);
    }

    /**
     * 清洗数据：删除不符合条件的记录
     *
     * @return 删除的记录数
     */
    @Override
    public int cleanTicketProfitData()
    {
        return ticketProfitMapper.cleanTicketProfitData();
    }


}
