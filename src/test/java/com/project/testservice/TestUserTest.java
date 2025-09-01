package com.project.testservice;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import com.project.dto.Logindto;
import com.project.entity.Users;
import com.project.repository.Usersrepo;
import com.project.service.IuserserviceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class TestUserTest {

    @Mock
    private Usersrepo usersrepo;

    @InjectMocks
    private IuserserviceImpl userservice;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCheckUser_ValidCredentials_ReturnsUser() {
        Logindto dto = new Logindto();
        dto.setName("test@example.com");
        dto.setPass("password123");

        Users user = new Users();
        user.setuMail("test@example.com");
        user.setUpass("password123");
        user.setUname("Test User");

        when(usersrepo.findByUMail("test@example.com")).thenReturn(Optional.of(user));

        Users result = userservice.checkUser(dto);

        assertNotNull(result);
        assertEquals("Test User", result.getUname());
    }

    @Test
    public void testCheckUser_InvalidEmail_ThrowsException() {
        Logindto dto = new Logindto();
        dto.setName("invalid@example.com");
        dto.setPass("password123");

        when(usersrepo.findByUMail("invalid@example.com")).thenReturn(Optional.empty());

        Exception exception = assertThrows(RuntimeException.class, () -> {
            userservice.checkUser(dto);
        });

        assertEquals("No Users Found Please Signup", exception.getMessage());
    }

    @Test
    public void testCheckUser_WrongPassword_ReturnsUserAnyway() {
        Logindto dto = new Logindto();
        dto.setName("test@example.com");
        dto.setPass("wrongpass");

        Users user = new Users();
        user.setuMail("test@example.com");
        user.setUpass("correctpass");
        user.setUname("Test User");

        when(usersrepo.findByUMail("test@example.com")).thenReturn(Optional.of(user));

        Users result = userservice.checkUser(dto);

       
        assertNotNull(result);
        assertEquals("Test User", result.getUname());
    }
}
