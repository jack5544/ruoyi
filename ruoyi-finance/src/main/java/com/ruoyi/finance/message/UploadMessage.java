package com.ruoyi.finance.message;

import java.io.Serializable;

/**
 * 上传消息对象
 */
public class UploadMessage implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 任务ID */
    private String taskId;

    /** 文件路径 */
    private String filePath;

    /** 文件类型 */
    private String fileType;

    /** 银行ID（资金分析平台使用） */
    private Long bankId;

    public UploadMessage() {}

    public UploadMessage(String taskId, String filePath, String fileType) {
        this.taskId = taskId;
        this.filePath = filePath;
        this.fileType = fileType;
    }

    public UploadMessage(String taskId, String filePath, String fileType, Long bankId) {
        this.taskId = taskId;
        this.filePath = filePath;
        this.fileType = fileType;
        this.bankId = bankId;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public Long getBankId() {
        return bankId;
    }

    public void setBankId(Long bankId) {
        this.bankId = bankId;
    }

    @Override
    public String toString() {
        return "UploadMessage{" +
                "taskId='" + taskId + '\'' +
                ", filePath='" + filePath + '\'' +
                ", fileType='" + fileType + '\'' +
                '}';
    }
}
