package com.manavcodes.order_service.service;

import com.manavcodes.order_service.dto.OrderItemRequest;
import com.manavcodes.order_service.dto.OrderItemResponse;
import com.manavcodes.order_service.dto.OrderRequest;
import com.manavcodes.order_service.dto.OrderResponse;
import com.manavcodes.order_service.entity.Order;
import com.manavcodes.order_service.entity.OrderItems;
import com.manavcodes.order_service.enums.OrderStatus;
import com.manavcodes.order_service.exceptions.OrderNotFoundException;
import com.manavcodes.order_service.repository.OrderRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderService {

    private final OrderRepository orderRepository;

    @Transactional
    public OrderResponse createOrder(OrderRequest request){
        Order order= new Order();
        order.setUserId(request.userId());
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(LocalDateTime.now());

        BigDecimal totalAmount = BigDecimal.ZERO;

        for(OrderItemRequest item : request.items()){

            OrderItems orderItem = new OrderItems();
            orderItem.setProductId(item.productId());
            orderItem.setQuantity(item.quantity());
            //unit price = 800 for now
            BigDecimal unitPrice = BigDecimal.valueOf(800L);
            BigDecimal lineTotal =unitPrice.multiply(BigDecimal.valueOf(item.quantity()));
            orderItem.setLineTotal(lineTotal);
            orderItem.setUnitPrice(unitPrice);
            order.addOrderItem(orderItem);

            totalAmount=totalAmount.add(lineTotal);
            orderItem.setOrder(order);

        }
        order.setTotalAmount(totalAmount);

        Order savedOrder = orderRepository.save(order);
        return mapToResponse(savedOrder);
    }

    public OrderResponse getOrderById(Long id){
        Order order = orderRepository.findById(id)
                .orElseThrow(()->
                        new OrderNotFoundException("Order not found with ID: "+id));
        return mapToResponse(order);
    }

    private OrderResponse mapToResponse(Order order){
        List<OrderItemResponse> itemResponses = order.getItems()
                .stream()
                .map(item -> new OrderItemResponse(
                        item.getProductId(),
                        item.getQuantity(),
                        item.getUnitPrice(),
                        item.getLineTotal()
                )).toList();
        return new OrderResponse(
                order.getId(),
                order.getUserId(),
                itemResponses,
                order.getTotalAmount(),
                order.getStatus(),
                order.getCreatedAt()
        );
    }

}
