package com.epam.autocode.spring.project.servise;

import com.epam.rd.autocode.spring.project.dto.UserDTO;
import com.epam.rd.autocode.spring.project.mapper.UserMapper;
import com.epam.rd.autocode.spring.project.model.User;
import com.epam.rd.autocode.spring.project.repo.UserRepository;
import com.epam.rd.autocode.spring.project.service.impl.UserServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void findAll_shouldReturnAllUsers() {
        User u1 = new User();
        User u2 = new User();

        when(userRepository.findAll()).thenReturn(List.of(u1, u2));

        List<User> result = userService.findAll();

        assertEquals(List.of(u1, u2), result);
    }

    @Test
    void findAllDTO_shouldReturnMappedDTOs() {
        User u1 = new User();
        User u2 = new User();
        UserDTO d1 = new UserDTO();
        UserDTO d2 = new UserDTO();

        when(userRepository.findAll()).thenReturn(List.of(u1, u2));
        when(userMapper.toDTO(u1)).thenReturn(d1);
        when(userMapper.toDTO(u2)).thenReturn(d2);

        List<UserDTO> result = userService.findAllDTO();

        assertEquals(List.of(d1, d2), result);
    }

    @Test
    void findDTOById_shouldReturnMappedDTO_whenFound() {
        UUID id = UUID.randomUUID();
        User user = new User();
        UserDTO dto = new UserDTO();

        when(userRepository.findById(id)).thenReturn(Optional.of(user));
        when(userMapper.toDTO(user)).thenReturn(dto);

        UserDTO result = userService.findDTOById(id.toString());

        assertEquals(dto, result);
    }

    @Test
    void findDTOById_shouldThrow_whenNotFound() {
        UUID id = UUID.randomUUID();
        when(userRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> userService.findDTOById(id.toString()));
    }

    @Test
    void save_shouldMapAndPersistUser() {
        UserDTO dto = new UserDTO();
        User user = new User();

        when(userMapper.toEntity(dto)).thenReturn(user);
        when(userRepository.save(user)).thenReturn(user);

        userService.save(dto);

        verify(userMapper).toEntity(dto);
        verify(userRepository).save(user);
    }

    @Test
    void update_shouldModifyAndSaveUser() {
        UUID id = UUID.randomUUID();
        UserDTO dto = new UserDTO();
        dto.setId(id.toString());

        User existing = new User();

        when(userRepository.findById(id)).thenReturn(Optional.of(existing));
        doNothing().when(userMapper).updateEntityFromDTO(dto, existing);
        when(userRepository.save(existing)).thenReturn(existing);

        userService.update(dto);

        verify(userMapper).updateEntityFromDTO(dto, existing);
        verify(userRepository).save(existing);
    }

    @Test
    void update_shouldThrow_whenUserNotFound() {
        UUID id = UUID.randomUUID();
        UserDTO dto = new UserDTO();
        dto.setId(id.toString());

        when(userRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> userService.update(dto));
    }

    @Test
    void deleteById_shouldDeleteUser() {
        UUID id = UUID.randomUUID();

        userService.deleteById(id.toString());

        verify(userRepository).deleteById(id);
    }
}