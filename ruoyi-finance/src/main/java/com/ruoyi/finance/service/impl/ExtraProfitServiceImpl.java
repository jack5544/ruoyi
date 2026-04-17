package com.ruoyi.finance.service.impl;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.finance.mapper.ExtraProfitMapper;
import com.ruoyi.finance.domain.ExtraProfit;
import com.ruoyi.finance.service.IExtraProfitService;

/**
 * 辅营利润表Service业务层处理
 *
 * @author ruoyi
 * @date 2026-02-25
 */
@Service
public class ExtraProfitServiceImpl implements IExtraProfitService {

    @Autowired
    private ExtraProfitMapper extraProfitMapper;

    /**
     * 查询辅营利润表列表
     *
     * @param extraProfit 辅营利润表
     * @return 辅营利润表
     */
    @Override
    public List<ExtraProfit> selectExtraProfitList(ExtraProfit extraProfit)
    {
        return extraProfitMapper.selectExtraProfitList(extraProfit);
    }

    /**
     * 新增辅营利润表
     *
     * @param extraProfit 辅营利润表
     * @return 结果
     */
    @Override
    public int insertExtraProfit(ExtraProfit extraProfit)
    {
        return extraProfitMapper.insertExtraProfit(extraProfit);
    }

    /**
     * 批量新增辅营利润表
     *
     * @param extraProfitList 辅营利润表列表
     * @return 结果
     */
    @Override
    public int batchInsertExtraProfit(List<ExtraProfit> extraProfitList)
    {
        return extraProfitMapper.batchInsertExtraProfit(extraProfitList);
    }

    /**
     * 修改辅营利润表
     *
     * @param extraProfit 辅营利润表
     * @return 结果
     */
    @Override
    public int updateExtraProfit(ExtraProfit extraProfit)
    {
        return extraProfitMapper.updateExtraProfit(extraProfit);
    }

    /**
     * 批量删除辅营利润表
     *
     * @param orderNums 需要删除的辅营利润表订单号
     * @return 结果
     */
    @Override
    public int deleteExtraProfitByOrderNums(String[] orderNums)
    {
        return extraProfitMapper.deleteExtraProfitByOrderNums(orderNums);
    }

    /**
     * 清洗数据：删除 platform_receivable_cny IS NULL 的记录
     *
     * @return 删除的记录数
     */
    @Override
    public int cleanExtraProfitData()
    {
        return extraProfitMapper.cleanExtraProfitData();
    }
}
