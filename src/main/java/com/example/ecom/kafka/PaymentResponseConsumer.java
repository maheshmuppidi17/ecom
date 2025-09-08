package com.example.ecom.kafka;
import com.example.ecom.kafka.PaymentResponseEvent;
import com.example.ecom.serviceImpl.OrderServiceImpl;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PaymentResponseConsumer {

    private final OrderServiceImpl orderService;

    public PaymentResponseConsumer(OrderServiceImpl orderService) {
        this.orderService = orderService;
    }

    @KafkaListener(topics = "payment-responses", groupId = "ecom-service-group")
    public void consumePaymentResponse(PaymentResponseEvent responseEvent) {
        System.out.println("Payment response received from Kafka: " 
                           + responseEvent.getCorrelationId() 
                           + " -> " + responseEvent.getStatus());

       
        orderService.handlePaymentResponse(responseEvent);
    }
}

