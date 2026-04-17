package com.ruoyi.finance.controller;

import java.io.File;
import java.util.*;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.finance.config.RabbitMQConfig;
import com.ruoyi.finance.domain.BankTransaction;
import com.ruoyi.finance.domain.UploadTask;
import com.ruoyi.finance.message.UploadMessage;
import com.ruoyi.finance.service.IBankTransactionService;
import com.ruoyi.finance.service.IUploadTaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * 银行流水Controller
 */
@RestController
@RequestMapping("/fund/bankTransaction")
public class BankTransactionController extends BaseController {

    private static final Logger logger = LoggerFactory.getLogger(BankTransactionController.class);
    private static final String TEMP_FILE_PATH = "/home/ruoyi/upload/temp/";

    @Autowired
    private IBankTransactionService bankTransactionService;

    @Autowired
    private IUploadTaskService uploadTaskService;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    /** 上传银行流水 */
    @PostMapping("/upload")
    public AjaxResult upload(@RequestParam("file") MultipartFile file,
                             @RequestParam("bankId") Long bankId) {
        try {
            String fileName = file.getOriginalFilename();

            // 检查重复文件
            if (uploadTaskService.isDuplicateFile(fileName, bankId)) {
                return AjaxResult.error("该银行已上传过同名文件「" + fileName + "」，请勿重复上传");
            }

            String taskId = UUID.randomUUID().toString();
            String tempFilePath = TEMP_FILE_PATH + taskId + "_" + fileName;

            File tempFile = new File(tempFilePath);
            if (!tempFile.getParentFile().exists()) {
                tempFile.getParentFile().mkdirs();
            }
            file.transferTo(tempFile);

            // 创建任务
            UploadTask task = new UploadTask();
            task.setTaskId(taskId);
            task.setFileName(fileName);
            task.setFileType("bank_statement");
            task.setBankId(bankId);
            task.setFilePath(tempFilePath);
            task.setStatus("pending");
            task.setProgress(0);
            uploadTaskService.createTask(task);

            // 发送MQ消息
            UploadMessage message = new UploadMessage(taskId, tempFilePath, "bank_statement", bankId);
            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.UPLOAD_EXCHANGE,
                    RabbitMQConfig.BANK_STATEMENT_ROUTING_KEY,
                    message
            );

            Map<String, Object> result = new HashMap<>();
            result.put("taskId", taskId);
            result.put("message", "文件上传成功，正在处理中");
            return AjaxResult.success("任务已提交", result);

        } catch (Exception e) {
            logger.error("上传银行流水失败", e);
            return AjaxResult.error("上传失败：" + e.getMessage());
        }
    }

    /** 分页查询流水列表 */
    @GetMapping("/list")
    public TableDataInfo list(BankTransaction bankTransaction) {
        startPage();
        List<BankTransaction> list = bankTransactionService.selectBankTransactionList(bankTransaction);
        return getDataTable(list);
    }

    /** 按日汇总 */
    @GetMapping("/dailySummary")
    public AjaxResult dailySummary(@RequestParam Long bankId,
                                    @RequestParam String startDate,
                                    @RequestParam String endDate,
                                    @RequestParam(required = false) String summary) {
        return AjaxResult.success(bankTransactionService.selectDailySummary(bankId, startDate, endDate, summary));
    }

    /** 按周汇总 */
    @GetMapping("/weeklySummary")
    public AjaxResult weeklySummary(@RequestParam Long bankId,
                                     @RequestParam String startDate,
                                     @RequestParam String endDate,
                                     @RequestParam(required = false) String summary) {
        return AjaxResult.success(bankTransactionService.selectWeeklySummary(bankId, startDate, endDate, summary));
    }

    /** 某天明细 */
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam Long bankId,
                              @RequestParam String transDate) {
        return AjaxResult.success(bankTransactionService.selectTransactionDetail(bankId, transDate));
    }

    /** 按摘要关键字查某日期范围的收支汇总 */
    @GetMapping("/summaryByKeyword")
    public AjaxResult summaryByKeyword(@RequestParam Long bankId,
                                        @RequestParam String startDate,
                                        @RequestParam String endDate,
                                        @RequestParam String summary) {
        return AjaxResult.success(bankTransactionService.selectSummaryByKeyword(bankId, startDate, endDate, summary));
    }

    /** 查询银行流水上传历史 */
    @GetMapping("/uploadHistory")
    public AjaxResult uploadHistory() {
        return AjaxResult.success(uploadTaskService.selectBankUploadHistory());
    }

    /** 删除上传记录及对应流水数据 */
    @DeleteMapping("/upload/{taskId}")
    public AjaxResult deleteUpload(@PathVariable String taskId) {
        // 先删流水数据（upload_batch = taskId）
        bankTransactionService.deleteBankTransactionByBatch(taskId);
        // 再删任务记录
        uploadTaskService.deleteTaskById(taskId);
        return AjaxResult.success("删除成功");
    }
}
