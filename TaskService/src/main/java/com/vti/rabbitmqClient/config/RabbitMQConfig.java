 package com.vti.rabbitmqClient.config;

import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


import com.vti.rabbitmqClient.constants.Constants;


import org.springframework.amqp.core.Binding;


import org.springframework.amqp.core.Queue;


@Configuration
public class RabbitMQConfig {

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(Constants.EXCHANGE);
    }


    @Bean
    public Queue taskCreatedQueue() {
        return new Queue(Constants.QUEUE_TASK_CREATED);
    }


    @Bean
    public Binding bindingTaskCreated(Queue taskCreatedQueue, TopicExchange exchange) {
        return BindingBuilder.bind(taskCreatedQueue).to(exchange).with(Constants.ROUTING_KEY_TASK);
    }
}

