package com.epam.rd.autocode.spring.project.service;

import com.epam.rd.autocode.spring.project.dto.UserDTO;
import com.epam.rd.autocode.spring.project.model.Author;
import com.epam.rd.autocode.spring.project.model.User;

import java.util.List;

public interface UserService {

    List<UserDTO> findAllDTO();

    UserDTO findDTOById(String id);

    void save(UserDTO userDTO);

    void update(UserDTO userDTO);

    void deleteById(String id);

    List<User> findAll();
}
