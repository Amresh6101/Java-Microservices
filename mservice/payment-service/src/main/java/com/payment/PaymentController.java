package com.payment;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Value("${server.port}")
    private String port;

    @PostMapping
    public String processPayment(@RequestBody Map<String,Object> objectMap){
        return "✅ Payment processed by instance on port: " + port +
                " | Order ID: " + objectMap.get("orderId");
    }
}
