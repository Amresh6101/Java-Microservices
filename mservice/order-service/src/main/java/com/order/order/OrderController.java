package com.order.order;


import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {

    // Rest Template logic
//    private final RestTemplate restTemplate;
//
//    public OrderController(RestTemplate restTemplate) {
//        this.restTemplate = restTemplate;
//    }
//
//    // order service calling payment service
//
//    @PostMapping
//    public String placeOrder(@RequestBody Map<String,Object> order){
//
//        String paymentResponse=restTemplate.postForObject("http://localhost:8082/payments",
//                order,
//                String.class);
//        return "Order placed successfully! " + paymentResponse;
//    }

    // note if order service want to communicate with some another service
    // resttemplate adn feignClient sab issi me create kr;


    private  final PaymentTemplate paymentTemplate;

    public OrderController(PaymentTemplate paymentTemplate) {
        this.paymentTemplate = paymentTemplate;
    }

    @PostMapping
    public String placeOrder(@RequestBody Map<String,Object> order){
        String paymentResponse=paymentTemplate.processPayment(order);
        return "Order placed!!"+ paymentResponse;
    }
}
