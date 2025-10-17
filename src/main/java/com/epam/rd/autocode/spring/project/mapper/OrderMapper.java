package com.epam.rd.autocode.spring.project.mapper;

import com.epam.rd.autocode.spring.project.dto.OrderDTO;
import com.epam.rd.autocode.spring.project.model.Order;
import org.mapstruct.*;

import java.util.UUID;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        uses = {BookItemMapper.class},
        imports = {UUID.class}
)
public interface OrderMapper {

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "id", source = "id")
    OrderDTO toDTO(Order order);

    @Mapping(target = "user.id", source = "userId")
    @Mapping(target = "id", source = "id")
    Order toEntity(OrderDTO dto);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromDTO(OrderDTO dto, @MappingTarget Order entity);

}