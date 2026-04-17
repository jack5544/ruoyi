package com.ruoyi.finance.service;
import java.util.List;
import com.ruoyi.finance.domain.ExtraProfit;

/**
 * 辅营利润表Service接口
 *
 * @author ruoyi
 * @date 2026-02-25
 */
public interface IExtraProfitService {

    /**
     * 查询辅营利润表列表
     *
     * @param extraProfit 辅营利润表
     * @return 辅营利润表集合
     */
    public List<ExtraProfit> selectExtraProfitList(ExtraProfit extraProfit);

    /**
     * 新增辅营利润表
     *
     * @param extraProfit 辅营利润表
     * @return 结果
     */
    public int insertExtraProfit(ExtraProfit extraProfit);

    /**
     * 批量新增辅营利润表
     *
     * @param extraProfitList 辅营利润表列表
     * @return 结果
     */
    public int batchInsertExtraProfit(List<ExtraProfit> extraProfitList);

    /**
     * 修改辅营利润表
     *
     * @param extraProfit 辅营利润表
     * @return 结果
     */
    public int updateExtraProfit(ExtraProfit extraProfit);

    /**
     * 批量删除辅营利润表
     *
     * @param orderNums 需要删除的辅营利润表订单号集合
     * @return 结果
     */
    public int deleteExtraProfitByOrderNums(String[] orderNums);

    /**
     * 清洗数据：删除 platform_receivable_cny IS NULL 的记录
     *
     * @return 删除的记录数
     */
    public int cleanExtraProfitData();

}
