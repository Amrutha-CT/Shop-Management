package com.iron.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.iron.entity.ClothRate;
import com.iron.entity.Order;
import com.iron.repository.OrderRepository;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class OrderServiceImpl implements OrderService {

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private ClothRateService clothRateService;

	@Override
	public List<Order> getAllOrders() {
		return orderRepository.findAll();
	}

	@Override
	@Transactional
	public void processAndSaveOrder(Order order, HttpServletRequest request) {
		List<ClothRate> allRates = clothRateService.getAllClothRates();
		double grandTotal = 0;
		StringBuilder summary = new StringBuilder();

		for (ClothRate rate : allRates) {
			String quantityStr = request.getParameter("qty_" + rate.getId());
			if (quantityStr != null && !quantityStr.isEmpty()) {
				int qty = Integer.parseInt(quantityStr);
				if (qty > 0) {
					grandTotal += (qty * rate.getRate());
					summary.append(rate.getClothName()).append("(").append(qty).append(") ");
				}
			}
		}
		order.setTotalAmount(grandTotal);
		order.setItemsSummary(summary.toString());
		orderRepository.save(order);
	}

	@Override
	@Transactional
	public void togglePaymentStatus(Long id) {
		orderRepository.findById(id).ifPresent(order -> {
			order.setPaymentStatus(order.getPaymentStatus().equals("Pending") ? "Completed" : "Pending");
			orderRepository.save(order);
		});
	}

	@Override
	@Transactional
	public void toggleWorkStatus(Long id) {
		orderRepository.findById(id).ifPresent(order -> {
			order.setWorkStatus(order.getWorkStatus().equals("Pending") ? "Completed" : "Pending");
			orderRepository.save(order);
		});
	}

	@Override
	public void deleteOrder(Long id) {
		orderRepository.deleteById(id);
	}
}