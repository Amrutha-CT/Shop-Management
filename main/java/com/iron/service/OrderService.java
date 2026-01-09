package com.iron.service;

import com.iron.entity.Order;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

public interface OrderService {
    List<Order> getAllOrders();
    void processAndSaveOrder(Order order, HttpServletRequest request);
    void togglePaymentStatus(Long id);
    void toggleWorkStatus(Long id);
    void deleteOrder(Long id);
}