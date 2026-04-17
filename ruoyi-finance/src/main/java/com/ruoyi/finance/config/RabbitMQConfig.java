package com.ruoyi.finance.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

/**
 * RabbitMQ配置类
 *
 * @author ruoyi
 */
@Configuration
public class RabbitMQConfig {

    //交换机名称
    public static final String UPLOAD_EXCHANGE = "upload.exchange";

    //队列名称
    public static final String TICKET_PROFIT_QUEUE = "upload.ticket.queue";
    public static final String FLIGHT_CHANGE_QUEUE = "upload.flight.queue";
    public static final String EXTRA_PROFIT_QUEUE = "upload.extra.queue";
    public static final String BILLS_QUEUE = "upload.bills.queue";

    //路由键
    public static final String TICKET_PROFIT_ROUTING_KEY = "upload.ticket";
    public static final String FLIGHT_CHANGE_ROUTING_KEY = "upload.flight";
    public static final String EXTRA_PROFIT_ROUTING_KEY = "upload.extra";
    public static final String BILLS_ROUTING_KEY = "upload.bills";

    // 银行流水队列
    public static final String BANK_STATEMENT_QUEUE = "upload.bankStatement.queue";
    public static final String BANK_STATEMENT_ROUTING_KEY = "upload.bankStatement";

    // 死信交换机
    public static final String UPLOAD_DLX_EXCHANGE = "upload.dlx.exchange";

    // 死信队列
    public static final String TICKET_PROFIT_DLQ = "upload.ticket.dlq";
    public static final String FLIGHT_CHANGE_DLQ = "upload.flight.dlq";
    public static final String EXTRA_PROFIT_DLQ = "upload.extra.dlq";
    public static final String BILLS_DLQ = "upload.bills.dlq";
    public static final String BANK_STATEMENT_DLQ = "upload.bankStatement.dlq";

    // 死信路由键
    public static final String TICKET_PROFIT_DLK = "upload.ticket.dlk";
    public static final String FLIGHT_CHANGE_DLK = "upload.flight.dlk";
    public static final String EXTRA_PROFIT_DLK = "upload.extra.dlk";
    public static final String BILLS_DLK = "upload.bills.dlk";
    public static final String BANK_STATEMENT_DLK = "upload.bankStatement.dlk";

    /**
     * 消息转换器（使用 JSON 格式）
     */
    @Bean
    public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    /**
     * 声明交换机
     */
    @Bean
    public DirectExchange uploadExchange() {
        return new DirectExchange(UPLOAD_EXCHANGE, true, false);
    }

    /**
     * 声明死信交换机
     */
    @Bean
    public DirectExchange uploadDlxExchange() {
        return new DirectExchange(UPLOAD_DLX_EXCHANGE, true, false);
    }

    /**
     * 创建队列参数（配置死信）
     */
    private Map<String, Object> createQueueArgs(String dlxRoutingKey) {
        Map<String, Object> args = new HashMap<>();
        args.put("x-dead-letter-exchange", UPLOAD_DLX_EXCHANGE);
        args.put("x-dead-letter-routing-key", dlxRoutingKey);
        return args;
    }

    /**
     * 声明队列 - 票款利润表
     */
    @Bean
    public Queue ticketProfitQueue() {
        return QueueBuilder.durable(TICKET_PROFIT_QUEUE)
                .withArguments(createQueueArgs(TICKET_PROFIT_DLK))
                .build();
    }

    /**
     * 声明死信队列 - 票款利润表
     */
    @Bean
    public Queue ticketProfitDlq() {
        return QueueBuilder.durable(TICKET_PROFIT_DLQ).build();
    }

    /**
     * 声明队列 - 改签利润表
     */
    @Bean
    public Queue flightChangeQueue() {
        return QueueBuilder.durable(FLIGHT_CHANGE_QUEUE)
                .withArguments(createQueueArgs(FLIGHT_CHANGE_DLK))
                .build();
    }

    /**
     * 声明死信队列 - 改签利润表
     */
    @Bean
    public Queue flightChangeDlq() {
        return QueueBuilder.durable(FLIGHT_CHANGE_DLQ).build();
    }

    /**
     * 声明队列 - 辅营利润表
     */
    @Bean
    public Queue extraProfitQueue() {
        return QueueBuilder.durable(EXTRA_PROFIT_QUEUE)
                .withArguments(createQueueArgs(EXTRA_PROFIT_DLK))
                .build();
    }

    /**
     * 声明死信队列 - 辅营利润表
     */
    @Bean
    public Queue extraProfitDlq() {
        return QueueBuilder.durable(EXTRA_PROFIT_DLQ).build();
    }

    /**
     * 声明队列 - 账单表
     */
    @Bean
    public Queue billsQueue() {
        return QueueBuilder.durable(BILLS_QUEUE)
                .withArguments(createQueueArgs(BILLS_DLK))
                .build();
    }

    /**
     * 声明死信队列 - 账单表
     */
    @Bean
    public Queue billsDlq() {
        return QueueBuilder.durable(BILLS_DLQ).build();
    }

    /**
     * 绑定队列到交换机 - 票款利润表
     */
    @Bean
    public Binding ticketProfitBinding() {
        return BindingBuilder.bind(ticketProfitQueue())
                .to(uploadExchange())
                .with(TICKET_PROFIT_ROUTING_KEY);
    }

    /**
     * 绑定队列到交换机 - 改签利润表
     */
    @Bean
    public Binding flightChangeBinding() {
        return BindingBuilder.bind(flightChangeQueue())
                .to(uploadExchange())
                .with(FLIGHT_CHANGE_ROUTING_KEY);
    }

    /**
     * 绑定队列到交换机 - 辅营利润表
     */
    @Bean
    public Binding extraProfitBinding() {
        return BindingBuilder.bind(extraProfitQueue())
                .to(uploadExchange())
                .with(EXTRA_PROFIT_ROUTING_KEY);
    }

    /**
     * 绑定队列到交换机 - 账单表
     */
    @Bean
    public Binding billsBinding() {
        return BindingBuilder.bind(billsQueue())
                .to(uploadExchange())
                .with(BILLS_ROUTING_KEY);
    }

    /**
     * 声明队列 - 银行流水
     */
    @Bean
    public Queue bankStatementQueue() {
        return QueueBuilder.durable(BANK_STATEMENT_QUEUE)
                .withArguments(createQueueArgs(BANK_STATEMENT_DLK))
                .build();
    }

    /**
     * 声明死信队列 - 银行流水
     */
    @Bean
    public Queue bankStatementDlq() {
        return QueueBuilder.durable(BANK_STATEMENT_DLQ).build();
    }

    /**
     * 绑定队列到交换机 - 银行流水
     */
    @Bean
    public Binding bankStatementBinding() {
        return BindingBuilder.bind(bankStatementQueue())
                .to(uploadExchange())
                .with(BANK_STATEMENT_ROUTING_KEY);
    }

    /**
     * 绑定死信队列到死信交换机 - 票款利润表
     */
    @Bean
    public Binding ticketProfitDlqBinding() {
        return BindingBuilder.bind(ticketProfitDlq())
                .to(uploadDlxExchange())
                .with(TICKET_PROFIT_DLK);
    }

    /**
     * 绑定死信队列到死信交换机 - 改签利润表
     */
    @Bean
    public Binding flightChangeDlqBinding() {
        return BindingBuilder.bind(flightChangeDlq())
                .to(uploadDlxExchange())
                .with(FLIGHT_CHANGE_DLK);
    }

    /**
     * 绑定死信队列到死信交换机 - 辅营利润表
     */
    @Bean
    public Binding extraProfitDlqBinding() {
        return BindingBuilder.bind(extraProfitDlq())
                .to(uploadDlxExchange())
                .with(EXTRA_PROFIT_DLK);
    }

    /**
     * 绑定死信队列到死信交换机 - 账单表
     */
    @Bean
    public Binding billsDlqBinding() {
        return BindingBuilder.bind(billsDlq())
                .to(uploadDlxExchange())
                .with(BILLS_DLK);
    }

    /**
     * 绑定死信队列到死信交换机 - 银行流水
     */
    @Bean
    public Binding bankStatementDlqBinding() {
        return BindingBuilder.bind(bankStatementDlq())
                .to(uploadDlxExchange())
                .with(BANK_STATEMENT_DLK);
    }

}
