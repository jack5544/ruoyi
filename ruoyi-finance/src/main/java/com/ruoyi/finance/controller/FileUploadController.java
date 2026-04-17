package com.ruoyi.finance.controller;
import com.ruoyi.finance.config.RabbitMQConfig;
import com.ruoyi.finance.domain.*;
import com.ruoyi.finance.message.UploadMessage;
import com.ruoyi.finance.service.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.*;

import org.apache.poi.ss.usermodel.*;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;

import javax.servlet.http.HttpServletResponse;

/**
 * 文件上传Controller
 *
 * @author ruoyi
 * @date 2026-02-25
 */
@RestController
@RequestMapping("/finance/upload")
public class FileUploadController {

    private static final Logger logger = LoggerFactory.getLogger(FileUploadController.class);

    @Autowired
    private ITicketProfitService ticketProfitService;

    @Autowired
    private IFlightChangeService flightChangeService;

    @Autowired
    private IExtraProfitService extraProfitService;

    @Autowired
    private IBillsService billsService;

    //rabbitmq服务
    @Autowired
    private RabbitTemplate rabbitTemplate;

    //任务服务
    @Autowired
    private IUploadTaskService uploadTaskService;

    //临时文件存储路径
    private static final String TEMP_FILE_PATH = "/root/tsyfinance/upload/temp/";

    /**
     * 上传票款利润表
     */
    @PreAuthorize("@ss.hasPermi('finance:upload:ticketProfit')")
    @PostMapping("/ticketProfit")
    public AjaxResult uploadTicketProfit(@RequestParam("file") MultipartFile file)
    {
        try{
            //1.生成任务ID
            String taskId = UUID.randomUUID().toString();

            //2.保存文件到临时目录
            String fileName = file.getOriginalFilename();//获取原始文件名
            String tempFilePath = TEMP_FILE_PATH + taskId + "_" + fileName;//拼接临时文件路径

            File tempFile = new File(tempFilePath);

            if(!tempFile.getParentFile().exists()){
                tempFile.getParentFile().mkdirs();
            }

            file.transferTo(tempFile);//保存文件

            //3.创建任务
            UploadTask task = new UploadTask();
            task.setTaskId(taskId);
            task.setFileName(fileName);
            task.setFileType("ticket_profit");
            task.setFilePath(tempFilePath);
            task.setStatus("pending");
            task.setProgress(0);

            //任务插入数据库
            uploadTaskService.createTask(task);

            //创建消息对象
            UploadMessage message = new UploadMessage(
                    taskId,
                    tempFilePath,
                    "ticket_profit"
            );

            //4.发送消息到指定的交换机和路由键
            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.UPLOAD_EXCHANGE,//交换机名称
                    RabbitMQConfig.TICKET_PROFIT_ROUTING_KEY,
                    message
            );

            //5.返回任务ID给前端
            Map<String,Object> result = new HashMap<>();
            result.put("taskId",taskId);
            result.put("message","文件上传成功，正在处理中");

            return AjaxResult.success("任务已提交",result);

        }catch (Exception e){
            logger.error("保存上传文件失败", e);
            return AjaxResult.error("上传失败：" + e.getMessage());
        }



    }

    /**
     * 上传改签利润表
     */
    @PreAuthorize("@ss.hasPermi('finance:upload:flightChange')")
    @PostMapping("/flightChange")
    public AjaxResult uploadFlightChange(@RequestParam("file") MultipartFile file)
    {
        try{
            //1.生成任务ID
            String taskId = UUID.randomUUID().toString();

            //2.保存文件到临时目录
            String fileName = file.getOriginalFilename();//获取原始文件名
            String tempFilePath = TEMP_FILE_PATH + taskId + "_" + fileName;//拼接临时文件路径

            File tempFile = new File(tempFilePath);

            if(!tempFile.getParentFile().exists()){
                tempFile.getParentFile().mkdirs();
            }

            file.transferTo(tempFile);//保存文件

            //3.创建任务
            UploadTask task = new UploadTask();
            task.setTaskId(taskId);
            task.setFileName(fileName);
            task.setFileType("flight_change");
            task.setFilePath(tempFilePath);
            task.setStatus("pending");
            task.setProgress(0);

            //任务插入数据库
            uploadTaskService.createTask(task);

            //创建消息对象
            UploadMessage message = new UploadMessage(
                    taskId,
                    tempFilePath,
                    "flight_change"
            );

            //4.发送消息到指定的交换机和路由键
            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.UPLOAD_EXCHANGE,//交换机名称
                    RabbitMQConfig.FLIGHT_CHANGE_ROUTING_KEY,
                    message
            );

            //5.返回任务ID给前端
            Map<String,Object> result = new HashMap<>();
            result.put("taskId",taskId);
            result.put("message","文件上传成功，正在处理中");

            return AjaxResult.success("任务已提交",result);
        } catch (Exception e) {
            logger.error("保存上传文件失败", e);
            return AjaxResult.error("上传失败：" + e.getMessage());
        }

    }

    /**
     * 上传辅营利润表
     */
    @PreAuthorize("@ss.hasPermi('finance:upload:extraProfit')")
    @PostMapping("/extraProfit")
    public AjaxResult uploadExtraProfit(@RequestParam("file") MultipartFile file)
    {
        try{
            //1.生成任务ID
            String taskId = UUID.randomUUID().toString();

            //2.保存文件到临时目录
            String fileName = file.getOriginalFilename();//获取原始文件名
            String tempFilePath = TEMP_FILE_PATH + taskId + "_" + fileName;//拼接临时文件路径

            File tempFile = new File(tempFilePath);

            if(!tempFile.getParentFile().exists()){
                tempFile.getParentFile().mkdirs();
            }

            file.transferTo(tempFile);//保存文件

            //3.创建任务
            UploadTask task = new UploadTask();
            task.setTaskId(taskId);
            task.setFileName(fileName);
            task.setFileType("extra_profit");
            task.setFilePath(tempFilePath);
            task.setStatus("pending");
            task.setProgress(0);

            //任务插入数据库
            uploadTaskService.createTask(task);

            //创建消息对象
            UploadMessage message = new UploadMessage(
                    taskId,
                    tempFilePath,
                    "extra_profit"
            );

            //4.发送消息到指定的交换机和路由键
            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.UPLOAD_EXCHANGE,//交换机名称
                    RabbitMQConfig.EXTRA_PROFIT_ROUTING_KEY,
                    message
            );

            //5.返回任务ID给前端
            Map<String,Object> result = new HashMap<>();
            result.put("taskId",taskId);
            result.put("message","文件上传成功，正在处理中");

            return AjaxResult.success("任务已提交",result);
        } catch (Exception e) {
            logger.error("保存上传文件失败", e);
            return AjaxResult.error("上传失败：" + e.getMessage());
        }

    }

    /**
     * 上传账单表
     */
    @PreAuthorize("@ss.hasPermi('finance:upload:bills')")
    @PostMapping("/bills")
    public AjaxResult uploadBills(@RequestParam("file") MultipartFile file)
    {
        try{
            //1.生成任务ID
            String taskId = UUID.randomUUID().toString();

            //2.保存文件到临时目录
            String fileName = file.getOriginalFilename();//获取原始文件名
            String tempFilePath = TEMP_FILE_PATH + taskId + "_" + fileName;//拼接临时文件路径

            File tempFile = new File(tempFilePath);

            if(!tempFile.getParentFile().exists()){
                tempFile.getParentFile().mkdirs();
            }

            file.transferTo(tempFile);//保存文件

            //3.创建任务
            UploadTask task = new UploadTask();
            task.setTaskId(taskId);
            task.setFileName(fileName);
            task.setFileType("bills");
            task.setFilePath(tempFilePath);
            task.setStatus("pending");
            task.setProgress(0);

            //任务插入数据库
            uploadTaskService.createTask(task);

            //创建消息对象
            UploadMessage message = new UploadMessage(
                    taskId,
                    tempFilePath,
                    "bills"
            );

            //4.发送消息到指定的交换机和路由键
            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.UPLOAD_EXCHANGE,//交换机名称
                    RabbitMQConfig.BILLS_ROUTING_KEY,
                    message
            );

            //5.返回任务ID给前端
            Map<String,Object> result = new HashMap<>();
            result.put("taskId",taskId);
            result.put("message","文件上传成功，正在处理中");

            return AjaxResult.success("任务已提交",result);
        } catch (Exception e) {
            logger.error("保存上传文件失败", e);
            return AjaxResult.error("上传失败：" + e.getMessage());
        }

    }

    /**
     * 查询任务进度
     */
    @PreAuthorize("@ss.hasPermi('finance:upload:query')")
    @GetMapping("/task/{taskId}")
    public AjaxResult getTaskProgress(@PathVariable String taskId){
        try{
            //查询任务
            UploadTask task = uploadTaskService.getTaskById(taskId);

            if (task == null){
                return AjaxResult.error("任务不存在");
            }

            //返回任务信息
            Map<String,Object> result = new HashMap<>();
            result.put("taskId",task.getTaskId());
            result.put("fileName",task.getFileName());
            result.put("fileType",task.getFileType());
            result.put("status",task.getStatus()); //pending/processing/completed/failed
            result.put("progress",task.getProgress()); //0-100
            result.put("totalCount", task.getTotalCount());
            result.put("insertCount", task.getInsertCount());
            result.put("cleanCount", task.getCleanCount());
            result.put("finalCount", task.getFinalCount());
            result.put("inOutCount", task.getInOutCount());  // 一进一出订单数
            result.put("errorMsg", task.getErrorMsg());

            return AjaxResult.success(result);
        }catch (Exception e){
            logger.error("查询任务进度失败", e);
            return AjaxResult.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 生成一进一出报表
     */
    @PreAuthorize("@ss.hasPermi('finance:report:inOut')")
    @GetMapping("/bills/inOutReport")
    public void getInOutReport(HttpServletResponse response)
    {
        try
        {
            //1.查询数据
            List<Bills> list = billsService.selectInOutOrdersReport();

            //2.创建工作簿
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("一进一出报表");

            //3.创建表头
            Row headerRow = sheet.createRow(0);
            String[] headers = {"订单号", "平台订单号", "买家", "支付类型","币种","金额","交易时间","状态"};
            for (int i = 0; i < headers.length; i++)
            {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }

             //4.填充数据
            for (int i = 0; i < list.size(); i++){
                Row row = sheet.createRow(i + 1);
                Bills bill = list.get(i);

                row.createCell(0).setCellValue(bill.getOrderNo());
                row.createCell(1).setCellValue(bill.getPlatformOrderNo());
                row.createCell(2).setCellValue(bill.getBuyer());
                row.createCell(3).setCellValue(bill.getPaymentType());
                row.createCell(4).setCellValue(bill.getCurrency());
                row.createCell(5).setCellValue(bill.getAmount() != null ? bill.getAmount().doubleValue() : 0);
                row.createCell(6).setCellValue(bill.getTransactionTime() != null ? new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(bill.getTransactionTime()) : "");
                row.createCell(7).setCellValue(bill.getStatus());
            }

            // 5. 设置响应头
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("一进一出报表_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()), "UTF-8");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");

            // 6. 输出到响应流
            OutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();

        }
        catch (Exception e)
        {
            logger.error("生成一进一出报表失败", e);

        }
    }

    /**
     * 生成多P多R报表
     */
    @PreAuthorize("@ss.hasPermi('finance:report:multiPR')")
    @GetMapping("/bills/multiPRReport")
    public void getMultiPRReport(HttpServletResponse response)
    {
        try
        {
            //1.查询数据
            List<Map<String, Object>> list = billsService.selectMultiPRDetailReport();

            //2.创建工作簿
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("多P多R报表");

            //3.创建表头
            Row headerRow = sheet.createRow(0);
            String[] headers = {"平台订单号", "Purchase数量", "Refund数量","Purchase总额","Refund总额","净金额","总记录数"};

            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }

            //4.填充数据
            for (int i = 0; i < list.size(); i++) {
                Row row = sheet.createRow(i + 1);
                Map<String, Object> data = list.get(i);

                row.createCell(0).setCellValue(String.valueOf(data.get("platformOrderNo")));
                row.createCell(1).setCellValue(data.get("purchaseCount") != null ? ((Number) data.get("purchaseCount")).intValue() : 0);
                row.createCell(2).setCellValue(data.get("refundCount") != null ? ((Number) data.get("refundCount")).intValue() : 0);
                row.createCell(3).setCellValue(data.get("purchaseTotal") != null ? ((Number) data.get("purchaseTotal")).doubleValue() : 0);
                row.createCell(4).setCellValue(data.get("refundTotal") != null ? ((Number) data.get("refundTotal")).doubleValue() : 0);
                row.createCell(5).setCellValue(data.get("netAmount") != null ? ((Number) data.get("netAmount")).doubleValue() : 0);
                row.createCell(6).setCellValue(data.get("totalRecords") != null ? ((Number) data.get("totalRecords")).intValue() : 0);
            }


            // 5. 设置响应头
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("多P多R报表_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()), "UTF-8");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");

            // 6. 输出到响应流
            OutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();

        }
        catch (Exception e)
        {
            logger.error("生成多P多R报表失败", e);

        }
    }

    /**
     * 导出全部账单
     */
    @PreAuthorize("@ss.hasPermi('finance:report:all')")
    @GetMapping("/bills/allReport")
    public void getAllBillsReport(HttpServletResponse response)
    {
        try
        {
            // 1. 查询数据
            List<Bills> list = billsService.selectAllBills();

            // 2. 创建工作簿
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("全部账单");

            // 3. 创建表头
            Row headerRow = sheet.createRow(0);
            String[] headers = {"订单号", "平台订单号", "买家", "支付类型", "币种", "金额", "交易时间", "状态"};
            for (int i = 0; i < headers.length; i++)
            {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }

            // 4. 填充数据
            for (int i = 0; i < list.size(); i++){
                Row row = sheet.createRow(i + 1);
                Bills bill = list.get(i);

                row.createCell(0).setCellValue(bill.getOrderNo());
                row.createCell(1).setCellValue(bill.getPlatformOrderNo());
                row.createCell(2).setCellValue(bill.getBuyer());
                row.createCell(3).setCellValue(bill.getPaymentType());
                row.createCell(4).setCellValue(bill.getCurrency());
                row.createCell(5).setCellValue(bill.getAmount() != null ? bill.getAmount().doubleValue() : 0);
                row.createCell(6).setCellValue(bill.getTransactionTime() != null ? new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(bill.getTransactionTime()) : "");
                row.createCell(7).setCellValue(bill.getStatus() != null ? bill.getStatus() : "");
            }

            // 5. 设置响应头
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("全部账单_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()), "UTF-8");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");

            // 6. 输出到响应流
            OutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();

        }
        catch (Exception e)
        {
            logger.error("生成全部账单报表失败", e);
        }
    }

    /**
     * 导出票款利润表匹配成功报表
     */
    @PreAuthorize("@ss.hasPermi('finance:reconcile:ticketProfitMatched')")
    @GetMapping("/reconcile/ticketProfitMatched")
    public void getTicketProfitMatchedReport(HttpServletResponse response)
    {
        try
        {
            List<Map<String, Object>> list = billsService.selectTicketProfitMatchedReport();

            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("票款利润表匹配成功");

            Row headerRow = sheet.createRow(0);
            String[] headers = {"账单订单号", "票款订单号", "X产品订单号", "儿童订单号", "婴儿订单号", "乘客姓名", "航司", "CNY应收", "账单金额"};
            for (int i = 0; i < headers.length; i++)
            {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }

            for (int i = 0; i < list.size(); i++){
                Row row = sheet.createRow(i + 1);
                Map<String, Object> data = list.get(i);

                row.createCell(0).setCellValue(String.valueOf(data.get("billsOrderNo")));
                row.createCell(1).setCellValue(String.valueOf(data.get("tpOrderNum")));
                row.createCell(2).setCellValue(String.valueOf(data.get("xProductOrderNum")));
                row.createCell(3).setCellValue(String.valueOf(data.get("childOrderNum")));
                row.createCell(4).setCellValue(String.valueOf(data.get("infantOrderNum")));
                row.createCell(5).setCellValue(String.valueOf(data.get("passengerName")));
                row.createCell(6).setCellValue(String.valueOf(data.get("airline")));
                row.createCell(7).setCellValue(data.get("cnyReceivable") != null ? ((Number) data.get("cnyReceivable")).doubleValue() : 0);
                row.createCell(8).setCellValue(data.get("billsAmount") != null ? ((Number) data.get("billsAmount")).doubleValue() : 0);
            }

            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("票款利润表匹配成功_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()), "UTF-8");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");

            OutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        }
        catch (Exception e)
        {
            logger.error("生成票款利润表匹配成功报表失败", e);
        }
    }

    /**
     * 导出票款利润表匹配失败报表
     */
    @PreAuthorize("@ss.hasPermi('finance:reconcile:ticketProfitUnmatched')")
    @GetMapping("/reconcile/ticketProfitUnmatched")
    public void getTicketProfitUnmatchedReport(HttpServletResponse response)
    {
        try
        {
            List<Map<String, Object>> list = billsService.selectTicketProfitUnmatchedReport();

            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("票款利润表匹配失败");

            Row headerRow = sheet.createRow(0);
            String[] headers = {"订单号", "X产品订单号", "儿童订单号", "婴儿订单号", "乘客姓名", "航司", "CNY应收", "交易时间"};
            for (int i = 0; i < headers.length; i++)
            {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }

            for (int i = 0; i < list.size(); i++){
                Row row = sheet.createRow(i + 1);
                Map<String, Object> data = list.get(i);

                row.createCell(0).setCellValue(String.valueOf(data.get("orderNum")));
                row.createCell(1).setCellValue(String.valueOf(data.get("xProductOrderNum")));
                row.createCell(2).setCellValue(String.valueOf(data.get("childOrderNum")));
                row.createCell(3).setCellValue(String.valueOf(data.get("infantOrderNum")));
                row.createCell(4).setCellValue(String.valueOf(data.get("passengerName")));
                row.createCell(5).setCellValue(String.valueOf(data.get("airline")));
                row.createCell(6).setCellValue(data.get("cnyReceivable") != null ? ((Number) data.get("cnyReceivable")).doubleValue() : 0);
                row.createCell(7).setCellValue(String.valueOf(data.get("transactionTime")));
            }

            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("票款利润表匹配失败_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()), "UTF-8");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");

            OutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        }
        catch (Exception e)
        {
            logger.error("生成票款利润表匹配失败报表失败", e);
        }
    }

    /**
     * 导出辅营利润表匹配成功报表
     */
    @PreAuthorize("@ss.hasPermi('finance:reconcile:extraProfitMatched')")
    @GetMapping("/reconcile/extraProfitMatched")
    public void getExtraProfitMatchedReport(HttpServletResponse response)
    {
        try
        {
            List<Map<String, Object>> list = billsService.selectExtraProfitMatchedReport();

            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("辅营利润表匹配成功");

            Row headerRow = sheet.createRow(0);
            String[] headers = {"账单订单号", "票款订单号", "辅营订单号", "乘客姓名", "航司", "平台应收CNY", "账单金额"};
            for (int i = 0; i < headers.length; i++)
            {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }

            for (int i = 0; i < list.size(); i++){
                Row row = sheet.createRow(i + 1);
                Map<String, Object> data = list.get(i);

                row.createCell(0).setCellValue(String.valueOf(data.get("billsOrderNo")));
                row.createCell(1).setCellValue(String.valueOf(data.get("epOrderNum")));
                row.createCell(2).setCellValue(String.valueOf(data.get("ancillaryOrderNum")));
                row.createCell(3).setCellValue(String.valueOf(data.get("passengerName")));
                row.createCell(4).setCellValue(String.valueOf(data.get("airline")));
                row.createCell(5).setCellValue(data.get("platformReceivableCny") != null ? ((Number) data.get("platformReceivableCny")).doubleValue() : 0);
                row.createCell(6).setCellValue(data.get("billsAmount") != null ? ((Number) data.get("billsAmount")).doubleValue() : 0);
            }

            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("辅营利润表匹配成功_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()), "UTF-8");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");

            OutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        }
        catch (Exception e)
        {
            logger.error("生成辅营利润表匹配成功报表失败", e);
        }
    }

    /**
     * 导出辅营利润表匹配失败报表
     */
    @PreAuthorize("@ss.hasPermi('finance:reconcile:extraProfitUnmatched')")
    @GetMapping("/reconcile/extraProfitUnmatched")
    public void getExtraProfitUnmatchedReport(HttpServletResponse response)
    {
        try
        {
            List<Map<String, Object>> list = billsService.selectExtraProfitUnmatchedReport();

            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("辅营利润表匹配失败");

            Row headerRow = sheet.createRow(0);
            String[] headers = {"订单号", "辅营订单号", "乘客姓名", "航司", "平台应收CNY", "支付时间", "平台"};
            for (int i = 0; i < headers.length; i++)
            {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }

            for (int i = 0; i < list.size(); i++){
                Row row = sheet.createRow(i + 1);
                Map<String, Object> data = list.get(i);

                row.createCell(0).setCellValue(String.valueOf(data.get("orderNum")));
                row.createCell(1).setCellValue(String.valueOf(data.get("ancillaryOrderNum")));
                row.createCell(2).setCellValue(String.valueOf(data.get("passengerName")));
                row.createCell(3).setCellValue(String.valueOf(data.get("airline")));
                row.createCell(4).setCellValue(data.get("platformReceivableCny") != null ? ((Number) data.get("platformReceivableCny")).doubleValue() : 0);
                row.createCell(5).setCellValue(String.valueOf(data.get("paymentTime")));
                row.createCell(6).setCellValue(String.valueOf(data.get("platform")));
            }

            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("辅营利润表匹配失败_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()), "UTF-8");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");

            OutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        }
        catch (Exception e)
        {
            logger.error("生成辅营利润表匹配失败报表失败", e);
        }
    }

    /**
     * 导出改签利润表匹配成功报表
     */
    @PreAuthorize("@ss.hasPermi('finance:reconcile:flightChangeMatched')")
    @GetMapping("/reconcile/flightChangeMatched")
    public void getFlightChangeMatchedReport(HttpServletResponse response)
    {
        try
        {
            List<Map<String, Object>> list = billsService.selectFlightChangeMatchedReport();

            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("改签利润表匹配成功");

            Row headerRow = sheet.createRow(0);
            String[] headers = {"账单订单号", "订单号", "改签订单号", "乘客姓名", "航司", "平台应收CNY", "账单金额"};
            for (int i = 0; i < headers.length; i++)
            {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }

            for (int i = 0; i < list.size(); i++){
                Row row = sheet.createRow(i + 1);
                Map<String, Object> data = list.get(i);

                row.createCell(0).setCellValue(String.valueOf(data.get("billsOrderNo")));
                row.createCell(1).setCellValue(String.valueOf(data.get("fcOrderNum")));
                row.createCell(2).setCellValue(String.valueOf(data.get("rebookingOrderNum")));
                row.createCell(3).setCellValue(String.valueOf(data.get("passengerName")));
                row.createCell(4).setCellValue(String.valueOf(data.get("airline")));
                row.createCell(5).setCellValue(data.get("platformReceivableCny") != null ? ((Number) data.get("platformReceivableCny")).doubleValue() : 0);
                row.createCell(6).setCellValue(data.get("billsAmount") != null ? ((Number) data.get("billsAmount")).doubleValue() : 0);
            }

            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("改签利润表匹配成功_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()), "UTF-8");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");

            OutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        }
        catch (Exception e)
        {
            logger.error("生成改签利润表匹配成功报表失败", e);
        }
    }

    /**
     * 导出改签利润表匹配失败报表
     */
    @PreAuthorize("@ss.hasPermi('finance:reconcile:flightChangeUnmatched')")
    @GetMapping("/reconcile/flightChangeUnmatched")
    public void getFlightChangeUnmatchedReport(HttpServletResponse response)
    {
        try
        {
            List<Map<String, Object>> list = billsService.selectFlightChangeUnmatchedReport();

            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("改签利润表匹配失败");

            Row headerRow = sheet.createRow(0);
            String[] headers = {"改签订单号", "订单号", "原始金额", "类型", "乘客姓名", "航司", "账单订单号", "账单金额", "匹配状态"};
            for (int i = 0; i < headers.length; i++)
            {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }

            for (int i = 0; i < list.size(); i++){
                Row row = sheet.createRow(i + 1);
                Map<String, Object> data = list.get(i);

                row.createCell(0).setCellValue(String.valueOf(data.get("rebookingOrderNum")));
                row.createCell(1).setCellValue(String.valueOf(data.get("orderNum")));
                row.createCell(2).setCellValue(data.get("originalAmountBill") != null ? ((Number) data.get("originalAmountBill")).doubleValue() : 0);
                row.createCell(3).setCellValue(String.valueOf(data.get("type")));
                row.createCell(4).setCellValue(String.valueOf(data.get("passengerName")));
                row.createCell(5).setCellValue(String.valueOf(data.get("airline")));
                row.createCell(6).setCellValue(String.valueOf(data.get("billsOrderNo")));
                row.createCell(7).setCellValue(data.get("billsAmount") != null ? ((Number) data.get("billsAmount")).doubleValue() : 0);
                row.createCell(8).setCellValue(String.valueOf(data.get("matchStatus")));
            }

            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("改签利润表匹配失败_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()), "UTF-8");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");

            OutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        }
        catch (Exception e)
        {
            logger.error("生成改签利润表匹配失败报表失败", e);
        }
    }

}
