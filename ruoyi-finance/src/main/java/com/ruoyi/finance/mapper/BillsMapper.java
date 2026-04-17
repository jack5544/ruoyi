package com.ruoyi.finance.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.finance.domain.Bills;

/**
 * 账单表Mapper接口
 *
 * @author ruoyi
 * @date 2026-02-25
 */
public interface BillsMapper {

    /**
     * 查询账单表
     *
     * @param id 账单表主键
     * @return 账单表
     */
    public Bills selectBillsById(Long id);

    /**
     * 查询账单表列表
     *
     * @param bills 账单表
     * @return 账单表集合
     */
    public List<Bills> selectBillsList(Bills bills);

    /**
     * 新增账单表
     *
     * @param bills 账单表
     * @return 结果
     */
    public int insertBills(Bills bills);

    /**
     * 批量新增账单表
     *
     * @param billsList 账单表列表
     * @return 结果
     */
    public int batchInsertBills(List<Bills> billsList);

    /**
     * 修改账单表
     *
     * @param bills 账单表
     * @return 结果
     */
    public int updateBills(Bills bills);

    /**
     * 删除账单表
     *
     * @param id 账单表主键
     * @return 结果
     */
    public int deleteBillsById(Long id);

    /**
     * 批量删除账单表
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBillsByIds(Long[] ids);

    /**
     * 标记一进一出订单
     * 更新 status = '一进一出'，条件：
     * 1. 同时有 Purchase 和 Refund
     * 2. Purchase 和 Refund 数量相等
     * 3. 总金额接近 0
     *
     * @return 更新的记录数
     */
    public int markInOutOrders();

    /**
     * 查询一进一出订单数量
     *
     * @return 一进一出订单数量
     */
    public int countInOutOrders();

    /**
     * 删除一进一出中金额为0的记录
     *
     * @return 删除的记录数
     */
    public int deleteZeroAmountInOutOrders();

    /**
     * 删除账单中金额为0的记录
     *
     * @return 删除的记录数
     */
    public int deleteZeroAmountOrders();

    /**
     * 查询一进一出报表数据
     *
     * @return 一进一出订单列表
     */
    public List<Bills> selectInOutOrdersReport();

    /**
     * 查询多P多R报表数据
     *
     * @return 多P多R统计列表
     */
    public List<Map<String,Object>> selectMultiPRReport();

    /**
     * 标记多P多R订单
     *
     * @return 更新的记录数
     */
    int markMultiPROrders();

    /**
     * 查看多P多R详细订单
     *
     * @return 更新的记录数
     */
    public List<Map<String,Object>> selectMultiPRDetailReport();

    /**
     * 查询全部账单
     */
    List<Bills> selectAllBills();

    /**
     * 票款利润表与账单匹配成功
     */
    List<Map<String, Object>> selectTicketProfitMatchedReport();

    /**
     * 票款利润表与账单匹配失败
     */
    List<Map<String, Object>> selectTicketProfitUnmatchedReport();

    /**
     * 辅营利润表与账单匹配成功报表
     */
    List<Map<String, Object>> selectExtraProfitMatchedReport();

    /**
     * 辅营利润表与账单匹配失败报表
     */
    List<Map<String, Object>> selectExtraProfitUnmatchedReport();

    /**
     * 改签利润表与账单匹配成功报表
     */
    List<Map<String, Object>> selectFlightChangeMatchedReport();

    /**
     * 改签利润表与账单匹配失败报表
     */
    List<Map<String, Object>> selectFlightChangeUnmatchedReport();


}
