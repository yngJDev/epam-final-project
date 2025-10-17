package com.epam.rd.autocode.spring.project.service;

import com.epam.rd.autocode.spring.project.dto.OrderDTO;
import com.epam.rd.autocode.spring.project.model.Order;

import java.util.*;

public interface OrderService {

    List<Order> findAll();

    OrderDTO findDTOById(UUID id);

    void save(OrderDTO orderDTO);

    OrderDTO update(UUID id, OrderDTO orderDTO);

    void deleteById(String id);

}
