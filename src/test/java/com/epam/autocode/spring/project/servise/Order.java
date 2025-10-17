package com.epam.autocode.spring.project.servise;

import com.epam.rd.autocode.spring.project.dto.OrderDTO;
import com.epam.rd.autocode.spring.project.exception.NotFoundException;
import com.epam.rd.autocode.spring.project.mapper.OrderMapper;
import com.epam.rd.autocode.spring.project.model.Order;
import com.epam.rd.autocode.spring.project.repo.OrderRepository;
import com.epam.rd.autocode.spring.project.service.impl.OrderServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private OrderMapper orderMapper;

    @InjectMocks
    private OrderServiceImpl orderService;

    @Test
    void save_shouldMapAndPersistOrder() {
        OrderDTO dto = new OrderDTO();
        dto.setId(null);
        dto.setUserId("123e4567-e89b-12d3-a456-426614174000");
        dto.setStatus("NEW");
        dto.setOrderDate(LocalDateTime.of(2025, 10, 14, 10, 10, 10));
        dto.setPrice(BigDecimal.valueOf(99.99));

        Order mappedOrder = new Order();
        mappedOrder.setId(UUID.randomUUID());
        mappedOrder.setStatus("New");
        mappedOrder.setPrice(BigDecimal.valueOf(99.99));

        when(orderMapper.toEntity(dto)).thenReturn(mappedOrder);
        when(orderRepository.save(mappedOrder)).thenReturn(mappedOrder);

        orderService.save(dto);

        verify(orderMapper).toEntity(dto);
        verify(orderRepository).save(mappedOrder);
    }

    @Test
    void findAll_shouldReturnAllOrders() {
        Order o1 = new Order();
        Order o2 = new Order();

        when(orderRepository.findAll()).thenReturn(List.of(o1, o2));

        List<Order> result = orderService.findAll();

        assertEquals(List.of(o1, o2), result);
    }

    @Test
    void findDTOById_shouldReturnMappedDTO_whenFound() {
        UUID id = UUID.randomUUID();
        Order order = new Order();
        OrderDTO dto = new OrderDTO();

        when(orderRepository.findById(id)).thenReturn(Optional.of(order));
        when(orderMapper.toDTO(order)).thenReturn(dto);

        OrderDTO result = orderService.findDTOById(id);

        assertEquals(dto, result);
    }

    @Test
    void findDTOById_shouldThrow_whenNotFound() {
        UUID id = UUID.randomUUID();
        when(orderRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> orderService.findDTOById(id));
    }

    @Test
    void update_shouldModifyAndReturnDTO() {
        UUID id = UUID.randomUUID();
        OrderDTO dto = new OrderDTO();
        Order existing = new Order();
        Order updated = new Order();
        OrderDTO resultDTO = new OrderDTO();

        when(orderRepository.findById(id)).thenReturn(Optional.of(existing));
        doNothing().when(orderMapper).updateEntityFromDTO(dto, existing);
        when(orderRepository.save(existing)).thenReturn(updated);
        when(orderMapper.toDTO(updated)).thenReturn(resultDTO);

        OrderDTO result = orderService.update(id, dto);

        assertEquals(resultDTO, result);
    }

    @Test
    void update_shouldThrow_whenOrderNotFound() {
        UUID id = UUID.randomUUID();
        OrderDTO dto = new OrderDTO();

        when(orderRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> orderService.update(id, dto));
    }

    @Test
    void deleteById_shouldDeleteOrder() {
        UUID id = UUID.randomUUID();

        orderService.deleteById(id.toString());

        verify(orderRepository).deleteById(id);
    }
}