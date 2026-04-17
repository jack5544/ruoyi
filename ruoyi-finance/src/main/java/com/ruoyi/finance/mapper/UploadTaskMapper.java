package com.ruoyi.finance.mapper;

import com.ruoyi.finance.domain.UploadTask;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 上传任务 Mapper 接口
 */
public interface UploadTaskMapper {

    /**
     * 插入任务
     */
    int insertTask(UploadTask task);

    /**
     * 根据任务ID查询任务
     */
    UploadTask selectTaskById(@Param("taskId") String taskId);

    /**
     * 更新任务状态
     */
    int updateTaskStatus(@Param("taskId") String taskId, @Param("status") String status);

    /**
     * 更新任务进度
     */
    int updateTaskProgress(@Param("taskId") String taskId, @Param("progress") Integer progress);

    /**
     * 更新任务结果
     */
    int updateTaskResult(UploadTask task);

    /**
     * 更新任务错误信息
     */
    int updateTaskError(@Param("taskId") String taskId, @Param("errorMsg") String errorMsg);

    /**
     * 查询银行流水上传历史
     */
    List<UploadTask> selectBankUploadHistory();

    /**
     * 检查重复文件
     */
    int checkDuplicateFile(@Param("fileName") String fileName, @Param("bankId") Long bankId);

    /**
     * 删除上传任务
     */
    int deleteTaskById(@Param("taskId") String taskId);

}
