package com.epam.rd.autocode.spring.project.service.impl;

import com.epam.rd.autocode.spring.project.dto.OrderDTO;
import com.epam.rd.autocode.spring.project.exception.NotFoundException;
import com.epam.rd.autocode.spring.project.mapper.OrderMapper;
import com.epam.rd.autocode.spring.project.model.Order;
import com.epam.rd.autocode.spring.project.repo.OrderRepository;
import com.epam.rd.autocode.spring.project.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    @Override
    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    @Override
    public OrderDTO findDTOById(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        return orderMapper.toDTO(order);
    }

    @Override
    public void save(OrderDTO orderDTO) {
        Order order = orderMapper.toEntity(orderDTO);
        orderRepository.save(order);
    }

    @Override
    public void deleteById(String id) {
        orderRepository.deleteById(UUID.fromString(id));
    }

    @Override
    public OrderDTO update(UUID id, OrderDTO orderDTO) {
        Order order = findOrderById(id);
        orderMapper.updateEntityFromDTO(orderDTO, order);
        order = orderRepository.save(order);
        return orderMapper.toDTO(order);
    }

    private Order findOrderById(UUID id) {
        return orderRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException(Order.class, id.toString()));
    }

}
