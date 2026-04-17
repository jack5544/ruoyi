package com.ruoyi.finance.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.finance.mapper.FlightChangeMapper;
import com.ruoyi.finance.domain.FlightChange;
import com.ruoyi.finance.service.IFlightChangeService;

/**
 * 改签利润表Service业务层处理
 *
 * @author ruoyi
 * @date 2026-02-25
 */
@Service
public class FlightChangeServiceImpl implements  IFlightChangeService{

    @Autowired
    private FlightChangeMapper flightChangeMapper;

    /**
     * 查询改签利润表
     *
     * @param id 改签利润表主键
     * @return 改签利润表
     */
    @Override
    public FlightChange selectFlightChangeById(Long id)
    {
        return flightChangeMapper.selectFlightChangeById(id);
    }

    /**
     * 查询改签利润表列表
     *
     * @param flightChange 改签利润表
     * @return 改签利润表
     */
    @Override
    public List<FlightChange> selectFlightChangeList(FlightChange
                                                             flightChange)
    {
        return flightChangeMapper.selectFlightChangeList(flightChange);
    }

    /**
     * 新增改签利润表
     *
     * @param flightChange 改签利润表
     * @return 结果
     */
    @Override
    public int insertFlightChange(FlightChange flightChange)
    {
        return flightChangeMapper.insertFlightChange(flightChange);
    }

    /**
     * 批量新增改签利润表
     *
     * @param flightChangeList 改签利润表列表
     * @return 结果
     */
    @Override
    public int batchInsertFlightChange(List<FlightChange> flightChangeList)
    {
        return flightChangeMapper.batchInsertFlightChange(flightChangeList);
    }

    /**
     * 修改改签利润表
     *
     * @param flightChange 改签利润表
     * @return 结果
     */
    @Override
    public int updateFlightChange(FlightChange flightChange)
    {
        return flightChangeMapper.updateFlightChange(flightChange);
    }

    /**
     * 批量删除改签利润表
     *
     * @param ids 需要删除的改签利润表主键
     * @return 结果
     */
    @Override
    public int deleteFlightChangeByIds(Long[] ids)
    {
        return flightChangeMapper.deleteFlightChangeByIds(ids);
    }

    /**
     * 删除改签利润表信息
     *
     * @param id 改签利润表主键
     * @return 结果
     */
    @Override
    public int deleteFlightChangeById(Long id)
    {
        return flightChangeMapper.deleteFlightChangeById(id);
    }

    /**
     * 清洗数据：删除 platform_receivable = 0 的记录
     *
     * @return 删除的记录数
     */
    @Override
    public int cleanFlightChangeData()
    {
        return flightChangeMapper.cleanFlightChangeData();
    }
}
