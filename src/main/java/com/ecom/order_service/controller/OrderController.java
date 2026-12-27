package com.ecom.order_service.controller;

//import com.ecom.order_service.dtos.OrderDtos;
import com.ecom.order_service.dtos.OrderRequestDtos;
import com.ecom.order_service.dtos.OrderResponceDto;
import com.ecom.order_service.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class OrderController
{
    private OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/orders")
    public ResponseEntity<OrderResponceDto> createOrder(@RequestBody OrderRequestDtos orderDto) {
        OrderResponceDto orderDtos = orderService.createOrder(orderDto);
        return ResponseEntity.status(HttpStatus.OK).body(orderDtos);
    }

    @GetMapping("/fetchAll")
    public ResponseEntity<List<OrderResponceDto>> fetchAllData()
    {
        List<OrderResponceDto> result = orderService.fetchAll();
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }


}
