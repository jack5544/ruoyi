package com.ruoyi.finance.service;

import java.util.List;
import com.ruoyi.finance.domain.FlightChange;
/**
 * 改签利润表Service接口
 *
 * @author ruoyi
 * @date 2026-02-25
 */
public interface IFlightChangeService {

    /**
     * 查询改签利润表
     *
     * @param id 改签利润表主键
     * @return 改签利润表
     */
    public FlightChange selectFlightChangeById(Long id);

    /**
     * 查询改签利润表列表
     *
     * @param flightChange 改签利润表
     * @return 改签利润表集合
     */
    public List<FlightChange> selectFlightChangeList(FlightChange
                                                             flightChange);

    /**
     * 新增改签利润表
     *
     * @param flightChange 改签利润表
     * @return 结果
     */
    public int insertFlightChange(FlightChange flightChange);

    /**
     * 批量新增改签利润表
     *
     * @param flightChangeList 改签利润表列表
     * @return 结果
     */
    public int batchInsertFlightChange(List<FlightChange> flightChangeList);

    /**
     * 修改改签利润表
     *
     * @param flightChange 改签利润表
     * @return 结果
     */
    public int updateFlightChange(FlightChange flightChange);

    /**
     * 批量删除改签利润表
     *
     * @param ids 需要删除的改签利润表主键集合
     * @return 结果
     */
    public int deleteFlightChangeByIds(Long[] ids);

    /**
     * 删除改签利润表信息
     *
     * @param id 改签利润表主键
     * @return 结果
     */
    public int deleteFlightChangeById(Long id);

    /**
     * 清洗数据：删除 platform_receivable = 0 的记录
     *
     * @return 删除的记录数
     */
    public int cleanFlightChangeData();
}
