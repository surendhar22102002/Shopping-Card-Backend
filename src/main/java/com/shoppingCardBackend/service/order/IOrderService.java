package com.shoppingCardBackend.service.order;

import com.shoppingCardBackend.dto.OrderDto;
import com.shoppingCardBackend.model.Order;

import java.util.List;

public interface IOrderService {
    Order placeOrder(Long userId);
    OrderDto getOrder(Long orderId);
    List<OrderDto> getUserOrders(Long userId);
}
