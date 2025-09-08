package com.example.ecom.serviceImpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ecom.kafka.PaymentRequestEvent;
import com.example.ecom.kafka.PaymentResponseEvent;
import com.example.ecom.exception.CartEmptyException;
import com.example.ecom.exception.CartNotFoundException;
import com.example.ecom.exception.PaymentFailedException;
import com.example.ecom.kafka.KafkaProducerService;
import com.example.ecom.model.Cart;
import com.example.ecom.model.Offer;
import com.example.ecom.model.Order;
import com.example.ecom.repo.CartRepository;
import com.example.ecom.repo.OrderRepository;
import com.example.ecom.service.OfferService;
import com.example.ecom.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private KafkaProducerService kafkaProducerService;

    @Autowired
    private OfferService offerService;

    private ConcurrentHashMap<String, CompletableFuture<PaymentResponseEvent>> pendingRequests = new ConcurrentHashMap<>();

    @Override
    public String checkout(String userId, String accountNumber, String offerCode) {

        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new CartNotFoundException("Cart not found for user " + userId));

        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            throw new CartEmptyException("Cart is empty for user " + userId);
        }

        double total = cart.calculateTotal();
        if (offerCode != null && !offerCode.isEmpty()) {
            Offer offer = offerService.getOfferByCode(offerCode);
            double discount = (total * offer.getDiscountPercentage()) / 100.0;
            total -= discount;
        }

        Order order = new Order();
        order.setUserId(userId);
        order.setDateTime(LocalDateTime.now());
        order.setTotalAmount(total);
        order.setItems(new ArrayList<>(cart.getItems()));


        PaymentRequestEvent requestEvent = new PaymentRequestEvent(
                UUID.randomUUID().toString(),
                accountNumber,
                "ECOM123456",
                total
        );

        CompletableFuture<PaymentResponseEvent> future = new CompletableFuture<>();
        pendingRequests.put(requestEvent.getCorrelationId(), future);

        kafkaProducerService.sendPaymentRequest(requestEvent);

        PaymentResponseEvent response;
        try {
            response = future.get(); 
        } catch (Exception e) {
            throw new PaymentFailedException("Payment processing interrupted.");
        }

        if (!"SUCCESS".equalsIgnoreCase(response.getStatus())) {
            throw new PaymentFailedException("Payment failed");
        }

        orderRepository.save(order);
        order.setTransactionId(response.getTransactionId());

        kafkaProducerService.sendOrderEvent(order);


        cart.clear();
        cartRepository.save(cart);

        return "Order placed successfully! Order ID: " + order.getId() +
                "\nTransaction ID: " + response.getTransactionId() +
                "\nTotal Amount: ₹" + String.format("%.2f", total) +
                "\nDelivery is being processed. You will receive updates shortly.";
    }


    public List<Order> getUserOrders(String userId, int months) {
        LocalDateTime fromDate = LocalDateTime.now().minusMonths(months);
        return orderRepository.findByUserIdAndDateTimeAfter(userId, fromDate);
    }


    public void handlePaymentResponse(PaymentResponseEvent response) {
        CompletableFuture<PaymentResponseEvent> future = pendingRequests.remove(response.getCorrelationId());
        if (future != null) {
            future.complete(response);
        }
    }
}
