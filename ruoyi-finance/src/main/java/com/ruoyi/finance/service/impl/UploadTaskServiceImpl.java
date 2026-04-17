package com.ruoyi.finance.service.impl;

import com.ruoyi.finance.domain.UploadTask;
import com.ruoyi.finance.mapper.UploadTaskMapper;
import com.ruoyi.finance.service.IUploadTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UploadTaskServiceImpl implements IUploadTaskService {

    @Autowired
    private UploadTaskMapper uploadTaskMapper;

    @Override
    public int createTask(UploadTask task) {
        return uploadTaskMapper.insertTask(task);
    }

    @Override
    public UploadTask getTaskById(String taskId) {
        return uploadTaskMapper.selectTaskById(taskId);
    }

    @Override
    public int updateTaskStatus(String taskId, String status) {
        return uploadTaskMapper.updateTaskStatus(taskId,status);
    }

    @Override
    public int updateTaskProgress(String taskId, Integer progress) {
        return uploadTaskMapper.updateTaskProgress(taskId,progress);
    }

    @Override
    public int updateTaskResult(UploadTask task) {
        return uploadTaskMapper.updateTaskResult(task);
    }

    @Override
    public int updateTaskError(String taskId, String errorMsg) {
        return uploadTaskMapper.updateTaskError(taskId,errorMsg);
    }

    @Override
    public List<UploadTask> selectBankUploadHistory() {
        return uploadTaskMapper.selectBankUploadHistory();
    }

    @Override
    public boolean isDuplicateFile(String fileName, Long bankId) {
        return uploadTaskMapper.checkDuplicateFile(fileName, bankId) > 0;
    }

    @Override
    public int deleteTaskById(String taskId) {
        return uploadTaskMapper.deleteTaskById(taskId);
    }

}
