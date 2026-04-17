package com.ruoyi.finance.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 上传任务对象 upload_task
 */
public class UploadTask {

    /** 任务ID */
    private String taskId;

    /** 文件名 */
    private String fileName;

    /** 文件类型 */
    private String fileType;

    /** 关联银行ID（银行流水上传时使用） */
    private Long bankId;

    /** 银行名称（查询时关联显示） */
    private String bankName;

    /** 文件路径 */
    private String filePath;

    /** 状态 */
    private String status;

    /** 进度 */
    private Integer progress;

    /** 总数 */
    private Integer totalCount;

    /** 插入数 */
    private Integer insertCount;

    /** 清洗数 */
    private Integer cleanCount;

    /** 最终数 */
    private Integer finalCount;

    /** 一进一出数 */
    private Integer inOutCount;

    /** 错误信息 */
    private String errorMsg;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    // Getter 和 Setter 方法
    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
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

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getProgress() {
        return progress;
    }

    public void setProgress(Integer progress) {
        this.progress = progress;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public Integer getInsertCount() {
        return insertCount;
    }

    public void setInsertCount(Integer insertCount) {
        this.insertCount = insertCount;
    }

    public Integer getCleanCount() {
        return cleanCount;
    }

    public void setCleanCount(Integer cleanCount) {
        this.cleanCount = cleanCount;
    }

    public Integer getFinalCount() {
        return finalCount;
    }

    public void setFinalCount(Integer finalCount) {
        this.finalCount = finalCount;
    }

    public Integer getInOutCount() {
        return inOutCount;
    }

    public void setInOutCount(Integer inOutCount) {
        this.inOutCount = inOutCount;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
}
