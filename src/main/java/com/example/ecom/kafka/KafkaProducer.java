package com.example.ecom.kafka;

import com.example.ecom.dto.OrderEvent;
import com.example.ecom.kafka.PaymentRequestEvent;
import com.example.ecom.model.Order;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer implements KafkaProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void sendOrderEvent(Order order) {
        OrderEvent orderEvent = new OrderEvent(order);
        kafkaTemplate.send("order-events", orderEvent);
        System.out.println("Order event sent to Kafka: " + orderEvent.getId());
    }

    @Override
    public void sendPaymentRequest(PaymentRequestEvent event) {
        kafkaTemplate.send("payment-requests", event);
        System.out.println("Payment request sent to Kafka: " + event.getCorrelationId());
    }
}
