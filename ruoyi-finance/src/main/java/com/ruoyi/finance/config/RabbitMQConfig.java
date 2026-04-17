package com.ruoyi.finance.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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
     * 声明队列 - 票款利润表
     */
    @Bean
    public Queue ticketProfitQueue() {
        return new Queue(TICKET_PROFIT_QUEUE, true);
    }

    /**
     * 声明队列 - 改签利润表
     */
    @Bean
    public Queue flightChangeQueue() {
        return new Queue(FLIGHT_CHANGE_QUEUE, true);
    }

    /**
     * 声明队列 - 辅营利润表
     */
    @Bean
    public Queue extraProfitQueue() {
        return new Queue(EXTRA_PROFIT_QUEUE, true);
    }

    /**
     * 声明队列 - 账单表
     */
    @Bean
    public Queue billsQueue() {
        return new Queue(BILLS_QUEUE, true);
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
        return new Queue(BANK_STATEMENT_QUEUE, true);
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

}
