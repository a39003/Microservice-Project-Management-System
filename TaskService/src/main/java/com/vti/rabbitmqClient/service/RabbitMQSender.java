package com.vti.rabbitmqClient.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vti.entity.Task;
import com.vti.rabbitmqClient.constants.Constants;

@Service
public class RabbitMQSender {

        @Autowired
        private RabbitTemplate rabbitTemplate;

        public void sendTaskCreatedEvent(Task task) {
                // Tạo dữ liệu trước khi gửi
                String message = task.getTasksID() + ", " + task.getTitle() + ", " + task.getDescription() + ", " +
                        task.getStatus() + ", " + task.getDueDate() + ", " + task.getUserID()
                        + ", " + task.getProjectsID() + ", " + task.getCreatedAt();
                // Gửi dữ liệu tới Queue RabbitMQ
                rabbitTemplate.convertAndSend(
                        Constants.EXCHANGE,
                        Constants.ROUTING_KEY_TASK,
                        message);
                // Log thông báo gửi thành công
                System.out.println(" Sent message successfully to RabbitMQ Server: " + message);
        }

}
