package com.ecom.order_service.service;

//import com.ecom.order_service.dtos.OrderDtos;
import com.ecom.order_service.dtos.OrderRequestDtos;
import com.ecom.order_service.dtos.OrderResponceDto;
import com.ecom.order_service.model.Order;
import com.ecom.order_service.repo.OrderRepository;
import org.apache.catalina.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.jaxb.SpringDataJaxb;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.util.List;

@Service
public class OrderService
{
    private OrderRepository orderRepository;

    private final ModelMapper modelMapper;

    public OrderService(OrderRepository orderRepository, ModelMapper modelMapper) {
        this.orderRepository = orderRepository;
        this.modelMapper = modelMapper;
    }

    public OrderResponceDto createOrder(OrderRequestDtos orderDtos)
    {
           Order order = new Order();
//         Order order = modelMapper.map(orderDtos, Order.class);
           order.setQuantity(orderDtos.quantity());

//         OrderDtos orderDtos1 = new OrderDtos();
//         orderDtos1.setQuantity(order.getQuantity());

        Order order1 = orderRepository.save(order);
//        OrderResponceDto orderDtos1 = modelMapper.map(order1, OrderResponceDto.class);
        return new OrderResponceDto(order1.getOrderId(),
                order1.getQuantity()

        );
    }

    public List<OrderResponceDto> fetchAll()
    {
        return orderRepository.findAll()
                .stream()
                .map(obj -> new OrderResponceDto
                 (
                         obj.getOrderId(),
                         obj.getQuantity()))
                .toList();
    }
//    public OrderDtos createOrder(OrderDtos orderDtos)
//    {
//         Order order = modelMapper.map(orderDtos, Order.class);
//
////         OrderDtos orderDtos1 = new OrderDtos();
////         orderDtos1.setQuantity(order.getQuantity());
//
//         Order order1 = orderRepository.save(order);
//         OrderDtos orderDtos1 = modelMapper.map(order1, OrderDtos.class);
//         return orderDtos1;
//    }
}
