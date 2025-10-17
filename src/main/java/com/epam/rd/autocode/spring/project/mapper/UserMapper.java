package com.epam.rd.autocode.spring.project.mapper;

import com.epam.rd.autocode.spring.project.dto.UserDTO;
import com.epam.rd.autocode.spring.project.model.FullName;
import com.epam.rd.autocode.spring.project.model.User;
import com.epam.rd.autocode.spring.project.model.enums.AgeGroup;
import com.epam.rd.autocode.spring.project.model.enums.Language;
import org.mapstruct.*;

import java.util.UUID;

    @Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
            injectionStrategy = InjectionStrategy.CONSTRUCTOR,
            imports = {UUID.class, FullName.class, Language.class}
    )
    public interface UserMapper {

        //@Mapping(target = "id", expression = "java(user.getId() != null ? user.getId().toString() : null)")
        @Mapping(target = "id", source = "id")
        @Mapping(target = "firstName", source = "fullName.firstName")
        @Mapping(target = "lastName", source = "fullName.lastName")
        @Mapping(target = "middleName", source = "fullName.middleName")
        UserDTO toDTO(User user);

        //@Mapping(target = "id", expression = "java(userDTO.getId() != null ? UUID.fromString(userDTO.getId()) : null)")
        @Mapping(target = "id", source = "id")
        @Mapping(target = "fullName.firstName", source = "firstName")
        @Mapping(target = "fullName.lastName", source = "lastName")
        @Mapping(target = "fullName.middleName", source = "middleName")
        User toEntity(UserDTO userDTO);


        @Mapping(target = "fullName.firstName", source = "firstName")
        @Mapping(target = "fullName.lastName", source = "lastName")
        @Mapping(target = "fullName.middleName", source = "middleName")
        void updateEntityFromDTO(UserDTO dto, @MappingTarget User entity);

        default UUID map(String id) {
            if (id == null || id.isBlank()) return null;
            return UUID.fromString(id);
        }

        default String map(UUID id) {
            return id != null ? id.toString() : null;
        }

    }
