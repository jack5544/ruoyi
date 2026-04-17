package com.ruoyi.finance.consumer;

import com.ruoyi.finance.config.RabbitMQConfig;
import com.ruoyi.finance.domain.*;
import com.ruoyi.finance.message.UploadMessage;
import com.ruoyi.finance.service.*;
import com.rabbitmq.client.Channel;
import org.apache.poi.ss.usermodel.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.ruoyi.finance.service.IBankTransactionService;
import com.ruoyi.finance.domain.BankTransaction;
@Component
public class FileUploadConsumer {

    private static final Logger logger = LoggerFactory.getLogger(FileUploadConsumer.class);

    @Autowired
    private ITicketProfitService ticketProfitService;

    @Autowired
    private IFlightChangeService flightChangeService;

    @Autowired
    private IBillsService billsService;

    @Autowired
    private IExtraProfitService extraProfitService;

    @Autowired
    private IUploadTaskService uploadTaskService;

    @Autowired
    private IBankTransactionService bankTransactionService;

    /**
     * 监听票款利润表上传的消息队列，处理上传的文件
     * @param uploadMessage
     * @param message
     * @param channel
     */
    @RabbitListener(queues = RabbitMQConfig.TICKET_PROFIT_QUEUE)
    public void handleTicketProfitUpload(UploadMessage uploadMessage, Message message, Channel channel){

        //消息中获取任务id和内容
        String taskId = uploadMessage.getTaskId();
        String filePath = uploadMessage.getFilePath();
        long deliveryTag = message.getMessageProperties().getDeliveryTag();

        logger.info("开始处理票款利润表上传，任务ID：{}，文件路径：{}，deliveryTag：{}", taskId, filePath, deliveryTag);

        try{
            //更新状态
            uploadTaskService.updateTaskStatus(taskId,"processing");
            uploadTaskService.updateTaskProgress(taskId,10);

            //读取文件并解析
            List<TicketProfit> list = parseTicketProfitExcel(filePath);
            logger.info("解析完成，准备插入数据库，记录数：{}", list.size());

            //更新进度
            uploadTaskService.updateTaskProgress(taskId,40);

            //批量插入数据库
            int batchSize = 500;
            int insertCount = 0;
            for (int i = 0; i < list.size(); i += batchSize)
            {
                int end = Math.min(i + batchSize, list.size());
                List<TicketProfit> batch = list.subList(i, end);
                insertCount += ticketProfitService.batchInsertTicketProfit(batch);
            }
            logger.info("数据入库完成，插入记录数：{}", insertCount);

            uploadTaskService.updateTaskProgress(taskId,70);

            //清洗数据
            int cleanCount = ticketProfitService.cleanTicketProfitData();
            logger.info("数据清洗完成，删除记录数：{}", cleanCount);

            uploadTaskService.updateTaskProgress(taskId,90);

            //更新状态为完成
            UploadTask task = new UploadTask();
            task.setTaskId(taskId);
            task.setStatus("completed");           // 状态：完成
            task.setProgress(100);                 // 进度：100%
            task.setTotalCount(list.size());       // 总共解析了多少条
            task.setInsertCount(insertCount);      // 插入了多少条
            task.setCleanCount(cleanCount);        // 清洗了多少条
            task.setFinalCount(insertCount - cleanCount);  // 最终保留多少条
            uploadTaskService.updateTaskResult(task);

            logger.info("票款利润表处理完成，任务ID: {}", taskId);

            File tempFile = new File(filePath);
            if (tempFile.exists()) {
                tempFile.delete();
                logger.info("临时文件已删除: {}", filePath);
            }

            // 手动确认消息
            channel.basicAck(deliveryTag, false);
            logger.info("票款利润表消息已确认，deliveryTag: {}", deliveryTag);

        }catch (Exception e) {
            // ========== 异常处理 ==========
            // 如果处理过程中出错了怎么办？
            // - 更新任务状态为"失败"
            // - 记录错误信息
            // - 拒绝消息，使其进入死信队列
            logger.error("处理票款利润表失败，任务ID: {}", taskId, e);
            uploadTaskService.updateTaskError(taskId, e.getMessage());

            // 删除临时文件（即使失败也要删除）
            File tempFile = new File(filePath);
            if (tempFile.exists()) {
                tempFile.delete();
            }

            // 拒绝消息，不重新入队，使其进入死信队列
            try {
                channel.basicNack(deliveryTag, false, false);
                logger.info("票款利润表消息已拒绝，进入死信队列，deliveryTag: {}", deliveryTag);
            } catch (IOException ioException) {
                logger.error("拒绝消息失败，deliveryTag: {}", deliveryTag, ioException);
            }
        }
    }

    /**
     * 监听改签利润表上传的消息队列，处理上传的文件
     * @param uploadMessage
     * @param message
     * @param channel
     */
    @RabbitListener(queues =  RabbitMQConfig.FLIGHT_CHANGE_QUEUE)
    public void handleFlightChangeUpload(UploadMessage uploadMessage, Message message, Channel channel){

        String taskId = uploadMessage.getTaskId();
        String filePath = uploadMessage.getFilePath();
        long deliveryTag = message.getMessageProperties().getDeliveryTag();

        logger.info("开始处理改签利润表上传，任务ID：{}，文件路径：{}，deliveryTag：{}", taskId, filePath, deliveryTag);

        try{
            //1.更新状态
            uploadTaskService.updateTaskStatus(taskId,"processing");
            uploadTaskService.updateTaskProgress(taskId,10);

            //2.解析excel
            List<FlightChange> list = parseFlightChangeExcel(filePath);
            logger.info("解析完成，准备插入数据库，记录数：{}", list.size());
            uploadTaskService.updateTaskProgress(taskId,40);

            //3.批量入库
            int batchSize = 500;
            int insertCount = 0;
            for (int i = 0; i < list.size(); i += batchSize) {
                int end = Math.min(i + batchSize, list.size());
                List<FlightChange> batch = list.subList(i, end);
                insertCount += flightChangeService.batchInsertFlightChange(batch);
            }
            logger.info("数据入库完成，插入 {} 条", insertCount);
            uploadTaskService.updateTaskProgress(taskId, 70);

            // 4. 数据清洗
            int cleanCount = flightChangeService.cleanFlightChangeData();
            logger.info("数据清洗完成，删除 {} 条", cleanCount);
            uploadTaskService.updateTaskProgress(taskId, 90);

            // 5. 更新任务结果
            UploadTask task = new UploadTask();
            task.setTaskId(taskId);
            task.setStatus("completed");
            task.setProgress(100);
            task.setTotalCount(list.size());
            task.setInsertCount(insertCount);
            task.setCleanCount(cleanCount);
            task.setFinalCount(insertCount - cleanCount);
            uploadTaskService.updateTaskResult(task);

            logger.info("改签利润表处理完成，任务ID: {}", taskId);

            // 6. 删除临时文件
            File tempFile = new File(filePath);
            if (tempFile.exists()) {
                tempFile.delete();
                logger.info("临时文件已删除: {}", filePath);
            }

            // 手动确认消息
            channel.basicAck(deliveryTag, false);
            logger.info("改签利润表消息已确认，deliveryTag: {}", deliveryTag);

        }catch (Exception e) {
            logger.error("处理改签利润表失败，任务ID: {}", taskId, e);
            uploadTaskService.updateTaskError(taskId, e.getMessage());

            File tempFile = new File(filePath);
            if (tempFile.exists()) {
                tempFile.delete();
                logger.info("临时文件已删除: {}", filePath);
            }

            // 拒绝消息，不重新入队，使其进入死信队列
            try {
                channel.basicNack(deliveryTag, false, false);
                logger.info("改签利润表消息已拒绝，进入死信队列，deliveryTag: {}", deliveryTag);
            } catch (IOException ioException) {
                logger.error("拒绝消息失败，deliveryTag: {}", deliveryTag, ioException);
            }
        }
    }

    /*
    **监听辅营利润表上传的消息队列，处理上传的文件
     */
    @RabbitListener(queues = RabbitMQConfig.EXTRA_PROFIT_QUEUE)
    public void handleExtraProfitUpload(UploadMessage uploadMessage, Message message, Channel channel) {

        String taskId = uploadMessage.getTaskId();
        String filePath = uploadMessage.getFilePath();
        long deliveryTag = message.getMessageProperties().getDeliveryTag();

        logger.info("开始处理辅营利润表，任务ID: {}, 文件路径: {}, deliveryTag: {}", taskId, filePath, deliveryTag);

        try {
            // 1. 更新状态为处理中
            uploadTaskService.updateTaskStatus(taskId, "processing");
            uploadTaskService.updateTaskProgress(taskId, 10);

            // 2. 解析Excel
            List<ExtraProfit> list = parseExtraProfitExcel(filePath);
            logger.info("解析Excel完成，共 {} 条数据", list.size());
            uploadTaskService.updateTaskProgress(taskId, 40);

            // 3. 批量入库
            int batchSize = 500;
            int insertCount = 0;
            for (int i = 0; i < list.size(); i += batchSize) {
                int end = Math.min(i + batchSize, list.size());
                List<ExtraProfit> batch = list.subList(i, end);
                insertCount += extraProfitService.batchInsertExtraProfit(batch);
            }
            logger.info("数据入库完成，插入 {} 条", insertCount);
            uploadTaskService.updateTaskProgress(taskId, 70);

            // 4. 数据清洗
            int cleanCount = extraProfitService.cleanExtraProfitData();
            logger.info("数据清洗完成，删除 {} 条", cleanCount);
            uploadTaskService.updateTaskProgress(taskId, 90);

            // 5. 更新任务结果
            UploadTask task = new UploadTask();
            task.setTaskId(taskId);
            task.setStatus("completed");
            task.setProgress(100);
            task.setTotalCount(list.size());
            task.setInsertCount(insertCount);
            task.setCleanCount(cleanCount);
            task.setFinalCount(insertCount - cleanCount);
            uploadTaskService.updateTaskResult(task);

            logger.info("辅营利润表处理完成，任务ID: {}", taskId);

            // 6. 删除临时文件
            File tempFile = new File(filePath);
            if (tempFile.exists()) {
                tempFile.delete();
                logger.info("临时文件已删除: {}", filePath);
            }

            // 手动确认消息
            channel.basicAck(deliveryTag, false);
            logger.info("辅营利润表消息已确认，deliveryTag: {}", deliveryTag);

    }catch (Exception e){
            logger.error("处理辅营利润表失败，任务ID: {}", taskId, e);
            uploadTaskService.updateTaskError(taskId, e.getMessage());

            File tempFile = new File(filePath);
            if (tempFile.exists()) {
                tempFile.delete();
            }

            // 拒绝消息，不重新入队，使其进入死信队列
            try {
                channel.basicNack(deliveryTag, false, false);
                logger.info("辅营利润表消息已拒绝，进入死信队列，deliveryTag: {}", deliveryTag);
            } catch (IOException ioException) {
                logger.error("拒绝消息失败，deliveryTag: {}", deliveryTag, ioException);
            }
        }
    }

    /**
     * 监听账单表队列
     */
    @RabbitListener(queues = RabbitMQConfig.BILLS_QUEUE)
    public void handleBillsUpload(UploadMessage uploadMessage, Message message, Channel channel) {

        String taskId = uploadMessage.getTaskId();
        String filePath = uploadMessage.getFilePath();
        long deliveryTag = message.getMessageProperties().getDeliveryTag();

        logger.info("开始处理账单表，任务ID: {}, 文件路径: {}, deliveryTag: {}", taskId, filePath, deliveryTag);

        try {
            // 1. 更新状态为处理中
            uploadTaskService.updateTaskStatus(taskId, "processing");
            uploadTaskService.updateTaskProgress(taskId, 10);

            // 2. 解析Excel
            List<Bills> list = parseBillsExcel(filePath);
            logger.info("解析Excel完成，共 {} 条数据", list.size());
            uploadTaskService.updateTaskProgress(taskId, 30);

            // 3. 批量入库
            int batchSize = 500;
            int insertCount = 0;
            for (int i = 0; i < list.size(); i += batchSize) {
                int end = Math.min(i + batchSize, list.size());
                List<Bills> batch = list.subList(i, end);
                insertCount += billsService.batchInsertBills(batch);
            }
            logger.info("数据入库完成，插入 {} 条", insertCount);
            uploadTaskService.updateTaskProgress(taskId, 50);

            // 4. 标记一进一出订单
            int markCount = billsService.markInOutOrders();
            logger.info("标记一进一出订单完成，标记 {} 条", markCount);
            uploadTaskService.updateTaskProgress(taskId, 60);

            // 5. 标记多P多R订单
            int markMultiPRCount = billsService.markMultiPROrders();
            logger.info("标记多P多R订单完成，标记 {} 条", markMultiPRCount);
            uploadTaskService.updateTaskProgress(taskId, 70);


            // 6. 删除一进一出中金额为0的记录
            int deleteInOutCount = billsService.deleteZeroAmountInOutOrders();
            logger.info("删除零金额记录完成，删除 {} 条", deleteInOutCount);
            uploadTaskService.updateTaskProgress(taskId, 90);

            // 7. 查询一进一出订单数量
            int inOutCount = billsService.countInOutOrders();
            logger.info("一进一出订单数量: {}", inOutCount);
            uploadTaskService.updateTaskProgress(taskId, 80);

            //账单中为0的记录也删除
            int deleteCount = billsService.deleteZeroAmountOrders();
            logger.info("删除账单中零金额记录完成，删除 {} 条", deleteCount);
             uploadTaskService.updateTaskProgress(taskId, 95);
            // 8. 更新任务结果
            UploadTask task = new UploadTask();
            task.setTaskId(taskId);
            task.setStatus("completed");
            task.setProgress(100);
            task.setTotalCount(list.size());
            task.setInsertCount(insertCount);
            task.setCleanCount(deleteCount + deleteInOutCount);  // 账单表的清洗数是删除的零金额记录数
            task.setFinalCount(insertCount - deleteCount - deleteInOutCount);  // 最终保留的记录数
            task.setInOutCount(inOutCount);
            uploadTaskService.updateTaskResult(task);

            logger.info("账单表处理完成，任务ID: {}", taskId);

            // 9. 删除临时文件
            File tempFile = new File(filePath);
            if (tempFile.exists()) {
                tempFile.delete();
                logger.info("临时文件已删除: {}", filePath);
            }

            // 手动确认消息
            channel.basicAck(deliveryTag, false);
            logger.info("账单表消息已确认，deliveryTag: {}", deliveryTag);

        } catch (Exception e) {
            logger.error("处理账单表失败，任务ID: {}", taskId, e);
            uploadTaskService.updateTaskError(taskId, e.getMessage());

            File tempFile = new File(filePath);
            if (tempFile.exists()) {
                tempFile.delete();
            }

            // 拒绝消息，不重新入队，使其进入死信队列
            try {
                channel.basicNack(deliveryTag, false, false);
                logger.info("账单表消息已拒绝，进入死信队列，deliveryTag: {}", deliveryTag);
            } catch (IOException ioException) {
                logger.error("拒绝消息失败，deliveryTag: {}", deliveryTag, ioException);
            }
        }
    }

    /**
     * 监听银行流水上传的消息队列
     * @param uploadMessage
     * @param message
     * @param channel
     */
    @RabbitListener(queues = RabbitMQConfig.BANK_STATEMENT_QUEUE)
    public void handleBankStatementUpload(UploadMessage uploadMessage, Message message, Channel channel) {

        String taskId = uploadMessage.getTaskId();
        String filePath = uploadMessage.getFilePath();
        Long bankId = uploadMessage.getBankId();
        long deliveryTag = message.getMessageProperties().getDeliveryTag();

        logger.info("开始处理银行流水，任务ID: {}, bankId: {}, 文件: {}, deliveryTag: {}", taskId, bankId, filePath, deliveryTag);

        try {
            uploadTaskService.updateTaskStatus(taskId, "processing");
            uploadTaskService.updateTaskProgress(taskId, 10);

            // 通用解析
            List<BankTransaction> list = bankTransactionService.parseBankStatement(filePath, bankId, taskId);
            logger.info("解析完成，共 {} 条记录", list.size());
            uploadTaskService.updateTaskProgress(taskId, 40);

            // 批量入库
            int batchSize = 500;
            int insertCount = 0;
            for (int i = 0; i < list.size(); i += batchSize) {
                int end = Math.min(i + batchSize, list.size());
                insertCount += bankTransactionService.batchInsertBankTransaction(list.subList(i, end));
            }
            logger.info("数据入库完成，插入 {} 条", insertCount);
            uploadTaskService.updateTaskProgress(taskId, 90);

            // 更新任务结果
            UploadTask task = new UploadTask();
            task.setTaskId(taskId);
            task.setStatus("completed");
            task.setProgress(100);
            task.setTotalCount(list.size());
            task.setInsertCount(insertCount);
            task.setCleanCount(0);
            task.setFinalCount(insertCount);
            uploadTaskService.updateTaskResult(task);

            logger.info("银行流水处理完成，任务ID: {}", taskId);

            File tempFile = new File(filePath);
            if (tempFile.exists()) {
                tempFile.delete();
                logger.info("临时文件已删除: {}", filePath);
            }

            // 手动确认消息
            channel.basicAck(deliveryTag, false);
            logger.info("银行流水消息已确认，deliveryTag: {}", deliveryTag);

        } catch (Exception e) {
            logger.error("处理银行流水失败，任务ID: {}", taskId, e);
            uploadTaskService.updateTaskError(taskId, e.getMessage());

            File tempFile = new File(filePath);
            if (tempFile.exists()) {
                tempFile.delete();
            }

            // 拒绝消息，不重新入队，使其进入死信队列
            try {
                channel.basicNack(deliveryTag, false, false);
                logger.info("银行流水消息已拒绝，进入死信队列，deliveryTag: {}", deliveryTag);
            } catch (IOException ioException) {
                logger.error("拒绝消息失败，deliveryTag: {}", deliveryTag, ioException);
            }
        }
    }

    /**
     * 解析账单表 Excel
     */
    private List<Bills> parseBillsExcel(String filePath) throws Exception
    {
        List<Bills> list = new ArrayList<>();

        File file = new File(filePath);
        InputStream inputStream = new FileInputStream(file);
        Workbook workbook = WorkbookFactory.create(inputStream);
        Sheet sheet = workbook.getSheetAt(0);

        for (int i = 1; i <= sheet.getLastRowNum(); i++){
            Row row = sheet.getRow(i);
            if (row == null) continue;

            Bills bills = new Bills();

            bills.setOrderNo(getCellStringValue(row.getCell(0)));
            bills.setPlatformOrderNo(getCellStringValue(row.getCell(1)));
            bills.setBuyer(getCellStringValue(row.getCell(2)));
            bills.setPaymentType(getCellStringValue(row.getCell(3)));
            bills.setCurrency(getCellStringValue(row.getCell(4)));
            bills.setAmount(getCellBigDecimalValue(row.getCell(5)));
            bills.setDepositAccount(getCellBigDecimalValue(row.getCell(6)));
            bills.setCreditLimit(getCellBigDecimalValue(row.getCell(7)));
            bills.setCreditAccount(getCellBigDecimalValue(row.getCell(8)));
            bills.setCashAccount(getCellBigDecimalValue(row.getCell(9)));
            bills.setTempCreditAccount(getCellBigDecimalValue(row.getCell(10)));
            bills.setCashWithdrawalLimit(getCellBigDecimalValue(row.getCell(11)));
            bills.setAvailableBalance(getCellBigDecimalValue(row.getCell(12)));
            bills.setTransactionTime(getCellDateValue(row.getCell(13)));
            // 注意：status 和 airline 不在 Excel 中，后续处理时填充

            list.add(bills);
        }
        workbook.close();
        inputStream.close();
        return list;
    }

    /**
     * 解析辅营利润表 Excel
     */
    private List<ExtraProfit> parseExtraProfitExcel(String filePath)
            throws Exception
    {
        List<ExtraProfit> list = new ArrayList<>();

        File file = new File(filePath);
        InputStream inputStream = new FileInputStream(file);
        Workbook workbook = WorkbookFactory.create(inputStream);
        Sheet sheet = workbook.getSheetAt(0);
        for (int i = 1; i <= sheet.getLastRowNum(); i++){
            Row row = sheet.getRow(i);
            if (row == null) continue;

            ExtraProfit extraProfit = new ExtraProfit();

            extraProfit.setOrderType(getCellStringValue(row.getCell(0)));
            extraProfit.setPaymentTime(getCellDateValue(row.getCell(1)));
            extraProfit.setPlatform(getCellStringValue(row.getCell(2)));
            extraProfit.setOrderNum(getCellStringValue(row.getCell(3)));
            extraProfit.setAncillaryOrderNum(getCellStringValue(row.getCell(4)));
            extraProfit.setType(getCellStringValue(row.getCell(5)));
            extraProfit.setPlatformReceivable(getCellBigDecimalValue(row.getCell(6)));
            extraProfit.setPlatformReceivableCny(getCellBigDecimalValue(row.getCell(7)));
            extraProfit.setOriginalAmount(getCellBigDecimalValue(row.getCell(8)));
            extraProfit.setOriginalCurrency(getCellStringValue(row.getCell(9)));
            extraProfit.setCnyReceivable(getCellBigDecimalValue(row.getCell(10)));
            extraProfit.setTicketNum(getCellStringValue(row.getCell(11)));
            extraProfit.setAirline(getCellStringValue(row.getCell(12)));
            extraProfit.setDepartureTime(getCellDateValue(row.getCell(13)));
            extraProfit.setPriceAdjustmentType(getCellStringValue(row.getCell(14)));
            extraProfit.setBusinessType(getCellStringValue(row.getCell(15)));
            extraProfit.setPassengerName(getCellStringValue(row.getCell(16)));

            list.add(extraProfit);
        }
        workbook.close();
        inputStream.close();
        return list;
    }

    /**
     * 解析改签利润表 Excel
     */
    private List<FlightChange> parseFlightChangeExcel(String filePath)
            throws Exception
    {
        List<FlightChange> list = new ArrayList<>();

        File file = new File(filePath);

        //1.获取输入流
        InputStream inputStream = new FileInputStream(file);

        // 2.创建工作簿(支持 .xls 和 .xlsx)
        Workbook workbook = WorkbookFactory.create(inputStream);

        // 3.获取第一个工作表
        Sheet sheet = workbook.getSheetAt(0);


        //4.遍历行（跳过标题行）
        for (int i = 1; i <= sheet.getLastRowNum(); i++){
            Row row = sheet.getRow(i);
            if (row == null) continue;

            // 5.创建对象
            FlightChange flightChange = new FlightChange();

            // 6.读取单元格数据并设置属性（示例，实际根据列数和类型调整）
            flightChange.setTransactionTime(getCellDateValue(row.getCell(0)));
            flightChange.setPlatform(getCellStringValue(row.getCell(1)));
            flightChange.setOrderNum(getCellStringValue(row.getCell(2)));
            flightChange.setRebookingOrderNum(getCellStringValue(row.getCell(3)));
            flightChange.setType(getCellStringValue(row.getCell(4)));
            flightChange.setPlatformReceivable(getCellBigDecimalValue(row.getCell(5)));
            flightChange.setPlatformReceivableCny(getCellBigDecimalValue(row.getCell(6)));
            flightChange.setOriginalAmountBill(getCellBigDecimalValue(row.getCell(7)));
            flightChange.setOriginalCurrencyBill(getCellStringValue(row.getCell(8)));
            flightChange.setCnyReceivableBill(getCellBigDecimalValue(row.getCell(9)));
            flightChange.setTicketNum(getCellStringValue(row.getCell(10)));
            flightChange.setAirline(getCellStringValue(row.getCell(11)));
            flightChange.setDepartureTime(getCellStringValue(row.getCell(12)));
            flightChange.setFlightNum(getCellStringValue(row.getCell(13)));
            flightChange.setPriceAdjustType(getCellStringValue(row.getCell(14)));
            flightChange.setBusinessType(getCellStringValue(row.getCell(15)));
            flightChange.setPassengerName(getCellStringValue(row.getCell(16)));

            // 7. 添加到列表
            list.add(flightChange);
        }

        // 8.关闭工作簿和输入流
        workbook.close();
        inputStream.close();
        return list;
    }

    private List<TicketProfit> parseTicketProfitExcel(String filePath)
            throws Exception
    {
        List<TicketProfit> list = new ArrayList<>();

        File file = new File(filePath);
        InputStream inputStream = new FileInputStream(file);
        Workbook workbook = WorkbookFactory.create(inputStream);
        Sheet sheet = workbook.getSheetAt(0);
        for (int i = 1; i <= sheet.getLastRowNum(); i++){
            Row row = sheet.getRow(i);
            if (row == null) continue;

            TicketProfit ticketProfit = new TicketProfit();

            ticketProfit.setTransactionTime(getCellDateValue(row.getCell(0)));
            ticketProfit.setPlatform(getCellStringValue(row.getCell(1)));
            ticketProfit.setOrderNum(getCellStringValue(row.getCell(2)));
            ticketProfit.setxProductOrderNum(getCellStringValue(row.getCell(3)));
            ticketProfit.setChildOrderNum(getCellStringValue(row.getCell(4)));
            ticketProfit.setInfantOrderNum(getCellStringValue(row.getCell(5)));
            ticketProfit.setType(getCellStringValue(row.getCell(6)));
            ticketProfit.setDisplayPrice(getCellBigDecimalValue(row.getCell(7)));
            ticketProfit.setOriginalAmount(getCellBigDecimalValue(row.getCell(8)));
            ticketProfit.setOriginalCurrency(getCellStringValue(row.getCell(9)));
            ticketProfit.setCnyReceivable(getCellBigDecimalValue(row.getCell(10)));
            ticketProfit.setTicketNum(getCellStringValue(row.getCell(11)));
            ticketProfit.setAirline(getCellStringValue(row.getCell(12)));
            ticketProfit.setPassengerName(getCellStringValue(row.getCell(13)));
            ticketProfit.setFlightNum(getCellStringValue(row.getCell(14)));
            ticketProfit.setPriceAdjustType(getCellStringValue(row.getCell(15)));
            ticketProfit.setPriceAdjustDetail(getCellStringValue(row.getCell(16)));
            ticketProfit.setTripType(getCellStringValue(row.getCell(17)));
            ticketProfit.setIncludeBaggage(getCellStringValue(row.getCell(18)));
            ticketProfit.setChildQuantity(getCellIntegerValue(row.getCell(19)));
            ticketProfit.setOutboundProduct(getCellStringValue(row.getCell(20)));
            ticketProfit.setReturnProduct(getCellStringValue(row.getCell(21)));

            list.add(ticketProfit);
        }
        workbook.close();
        inputStream.close();
        return list;
    }

    /**
     * 获取单元格的字符串值
     */
    private String getCellStringValue(Cell cell)
    {
        if (cell == null) return null;

        switch (cell.getCellType())
        {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                // 如果是数字，转为字符串
                if (DateUtil.isCellDateFormatted(cell))
                {
                    return cell.getDateCellValue().toString();
                }
                else
                {
                    // 避免科学计数法
                    return String.valueOf((long) cell.getNumericCellValue());
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return null;
        }
    }

    private java.util.Date getCellDateValue(Cell cell)
    {
        if (cell == null) return null;

        try
        {
            if (cell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(cell))
            {
                return cell.getDateCellValue();
            }
            else if (cell.getCellType() == CellType.STRING)
            {
                // 如果是字符串，尝试解析
                String dateStr = cell.getStringCellValue();
                // 这里可以添加日期解析逻辑
                if (dateStr != null && !dateStr.trim().isEmpty())
                {
                    // 尝试解析常见的日期格式
                    java.text.SimpleDateFormat sdf = new
                            java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    return sdf.parse(dateStr);
                }
                return null;
            }
        }
        catch (Exception e)
        {
            logger.error("解析日期失败", e);
        }

        return null;
    }

    /**
     * 获取单元格的 BigDecimal 值
     */
    private java.math.BigDecimal getCellBigDecimalValue(Cell cell)
    {
        if (cell == null) return null;

        try
        {
            if (cell.getCellType() == CellType.NUMERIC)
            {
                return java.math.BigDecimal.valueOf(cell.getNumericCellValue());
            }
            else if (cell.getCellType() == CellType.STRING)
            {
                String value = cell.getStringCellValue();
                if (value != null && !value.trim().isEmpty())
                {
                    return new java.math.BigDecimal(value);
                }
            }
        }
        catch (Exception e)
        {
            logger.error("解析数字失败", e);
        }

        return null;
    }

    /**
     * 获取单元格的整数值
     */
    private Integer getCellIntegerValue(Cell cell)
    {
        if (cell == null) return null;

        try
        {
            if (cell.getCellType() == CellType.NUMERIC)
            {
                return (int) cell.getNumericCellValue();
            }
            else if (cell.getCellType() == CellType.STRING)
            {
                String value = cell.getStringCellValue();
                if (value != null && !value.trim().isEmpty())
                {
                    return Integer.parseInt(value);
                }
            }
        }
        catch (Exception e)
        {
            logger.error("解析整数失败", e);
        }

        return null;
    }

}
