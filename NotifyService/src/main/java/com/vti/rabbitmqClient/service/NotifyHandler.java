package com.vti.rabbitmqClient.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vti.service.EmailService;


@Service
public class NotifyHandler {

    @Autowired
    private EmailService emailService;


    public void handleAccountNotification(String message) {
        // Ở đây bạn có thể mở rộng: gửi email, push notification, ghi log, lưu DB,...
        System.out.println("You Create New Account Success, Thank you: " + message);

                //GỬI MAIL Ở ĐÂY
        emailService.sendEmail(
                "anh64004@gmail.com", // email người nhận
                "Task Created",
                "Bạn vừa tạo task mới:\n" + message
        );
    }
}
