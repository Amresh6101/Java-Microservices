package com.order.order;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

//@FeignClient(name = "payment-service",url = "http://localhost:8082") // after using eureka no need to use hard code url
// name of service to whom order wants to communicate
@FeignClient(name = "payment-service")
public interface PaymentTemplate {

    @PostMapping("/payments")
    String processPayment(@RequestBody Map<String, Object> order);
}
