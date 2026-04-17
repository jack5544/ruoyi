package com.ruoyi.finance.service;

import com.ruoyi.finance.domain.UploadTask;

import java.util.List;

/**
 * 上传任务 Service 接口
 */
public interface IUploadTaskService {

    /**
     * 创建任务
     */
    int createTask(UploadTask task);

    /**
     * 根据任务ID查询任务
     */
    UploadTask getTaskById(String taskId);

    /**
     * 更新任务状态
     */
    int updateTaskStatus(String taskId, String status);

    /**
     * 更新任务进度
     */
    int updateTaskProgress(String taskId, Integer progress);

    /**
     * 更新任务结果
     */
    int updateTaskResult(UploadTask task);

    /**
     * 更新任务错误信息
     */
    int updateTaskError(String taskId, String errorMsg);

    /**
     * 查询银行流水上传历史
     */
    List<UploadTask> selectBankUploadHistory();

    /**
     * 检查重复文件
     */
    boolean isDuplicateFile(String fileName, Long bankId);

    /**
     * 删除上传任务
     */
    int deleteTaskById(String taskId);
}
