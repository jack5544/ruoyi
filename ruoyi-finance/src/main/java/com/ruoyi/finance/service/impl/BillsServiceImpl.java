package com.ruoyi.finance.service.impl;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.finance.mapper.BillsMapper;
import com.ruoyi.finance.domain.Bills;
import com.ruoyi.finance.service.IBillsService;

/**
 * 账单表Service业务层处理
 *
 * @author ruoyi
 * @date 2026-02-25
 */
@Service
public class BillsServiceImpl implements IBillsService {

    @Autowired
    private BillsMapper billsMapper;

    /**
     * 查询账单表
     *
     * @param id 账单表主键
     * @return 账单表
     */
    @Override
    public Bills selectBillsById(Long id)
    {
        return billsMapper.selectBillsById(id);
    }

    /**
     * 查询账单表列表
     *
     * @param bills 账单表
     * @return 账单表
     */
    @Override
    public List<Bills> selectBillsList(Bills bills)
    {
        return billsMapper.selectBillsList(bills);
    }

    /**
     * 新增账单表
     *
     * @param bills 账单表
     * @return 结果
     */
    @Override
    public int insertBills(Bills bills)
    {
        return billsMapper.insertBills(bills);
    }

    /**
     * 批量新增账单表
     *
     * @param billsList 账单表列表
     * @return 结果
     */
    @Override
    public int batchInsertBills(List<Bills> billsList)
    {
        return billsMapper.batchInsertBills(billsList);
    }

    /**
     * 修改账单表
     *
     * @param bills 账单表
     * @return 结果
     */
    @Override
    public int updateBills(Bills bills)
    {
        return billsMapper.updateBills(bills);
    }

    /**
     * 批量删除账单表
     *
     * @param ids 需要删除的账单表主键
     * @return 结果
     */
    @Override
    public int deleteBillsByIds(Long[] ids)
    {
        return billsMapper.deleteBillsByIds(ids);
    }

    /**
     * 删除账单表信息
     *
     * @param id 账单表主键
     * @return 结果
     */
    @Override
    public int deleteBillsById(Long id)
    {
        return billsMapper.deleteBillsById(id);
    }

    /**
     * 标记一进一出订单
     *
     * @return 更新的记录数
     */
    @Override
    public int markInOutOrders()
    {
        return billsMapper.markInOutOrders();
    }

    /**
     * 查询一进一出订单数量
     *
     * @return 一进一出订单数量
     */
    @Override
    public int countInOutOrders()
    {
        return billsMapper.countInOutOrders();
    }

    /**
     * 删除一进一出中金额为0的记录
     *
     * @return 删除的记录数
     */
    @Override
    public int deleteZeroAmountInOutOrders()
    {
        return billsMapper.deleteZeroAmountInOutOrders();
    }

    /**
     * 删除账单中金额为0的记录
     *
     * @return 删除的记录数
     */
    @Override
    public int deleteZeroAmountOrders()
    {
        return billsMapper.deleteZeroAmountOrders();
    }

    /**
     * 查询一进一出报表数据
     *
     * @return 一进一出订单列表
     */
    @Override
    public List<Bills> selectInOutOrdersReport()
    {
        return billsMapper.selectInOutOrdersReport();
    }

    /**
     * 查询多P多R报表数据
     *
     * @return 多P多R统计列表
     */
    @Override
    public List<Map<String, Object>> selectMultiPRReport()
    {
        return billsMapper.selectMultiPRReport();
    }

    @Override
    public int markMultiPROrders() {
        return billsMapper.markMultiPROrders();
    }

    /**
     * 查询多P多R报表详细数据
     *
     * @return 多P多R统计列表
     */
    @Override
    public  List<Map<String, Object>> selectMultiPRDetailReport() {
        return billsMapper.selectMultiPRDetailReport();
    }

    @Override
    public List<Bills> selectAllBills() {
        return billsMapper.selectAllBills();
    }

    @Override
    public List<Map<String, Object>> selectTicketProfitMatchedReport() {
        return billsMapper.selectTicketProfitMatchedReport();
    }

    @Override
    public List<Map<String, Object>> selectTicketProfitUnmatchedReport() {
        return billsMapper.selectTicketProfitUnmatchedReport();
    }

    @Override
    public List<Map<String, Object>> selectExtraProfitMatchedReport() {
        return billsMapper.selectExtraProfitMatchedReport();
    }

    @Override
    public List<Map<String, Object>> selectExtraProfitUnmatchedReport() {
        return billsMapper.selectExtraProfitUnmatchedReport();
    }

    @Override
    public List<Map<String, Object>> selectFlightChangeMatchedReport() {
        return billsMapper.selectFlightChangeMatchedReport();
    }

    @Override
    public List<Map<String, Object>> selectFlightChangeUnmatchedReport() {
        return billsMapper.selectFlightChangeUnmatchedReport();
    }


}
