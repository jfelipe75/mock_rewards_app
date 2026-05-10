package user;

import com.rewardsapp.user.User;
import com.rewardsapp.user.UserRepository;
import com.rewardsapp.user.UserService;
import com.rewardsapp.user.dto.LogInRequest;
import com.rewardsapp.user.dto.RegisterRequest;
import com.rewardsapp.user.dto.UserResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class UserServiceTest {

    private UserRepository mockUserRepository;
    private PasswordEncoder mockPasswordEncoder;
    private UserService sut;

    @BeforeEach
    public void setUp() {
        mockUserRepository = mock(UserRepository.class);
        mockPasswordEncoder = mock(PasswordEncoder.class);
        sut = new UserService(mockUserRepository, mockPasswordEncoder);
    }

    @DisplayName("registerUser: should call repository.save() exactly once when input is valid")
    @Test
    public void registerUser_withValidInput_shouldCallSaveOnce() {
        // --- GIVEN ---
        // Build the request DTO the same way the controller would before calling the service
        RegisterRequest request = new RegisterRequest(
                "felipe99",
                "password123",
                "fElipe",
                "gaRcia",
                "jfelipe23@gmail.com",
                LocalDate.of(1999, 3, 23)
        );

        // Stub: tell the mock what to return for specific calls.
        // Without these, existsByUsername/existsByEmail return false by default (Mockito default for boolean),
        // but being explicit makes the test's intent clear.
        when(mockUserRepository.existsByUsername("felipe99")).thenReturn(false);
        when(mockUserRepository.existsByEmail("jfelipe23@gmail.com")).thenReturn(false);

        // Stub passwordEncoder so it returns a predictable value instead of running BCrypt.
        // Without this stub, encode() would return null, causing a NullPointerException in UserService.
        when(mockPasswordEncoder.encode("password123")).thenReturn("hashedPassword");

        // Stub save() to return a User — UserService reads from the returned object to build the response.
        // any(User.class) matches whatever User object UserService constructs internally.
        when(mockUserRepository.save(any(User.class))).thenReturn(
                new User("felipe99", "hashedPassword", "Felipe", "Garcia",
                        "jfelipe23@gmail.com", LocalDate.of(1999, 3, 23))
        );

        // --- WHEN ---
        // Call the real method on UserService — this is the only real code running
        UserResponse response = sut.registerUser(request);

        // --- THEN ---
        // verify() checks that repository.save() was called exactly once during registerUser().
        // This confirms the user was actually persisted and not silently skipped.
        verify(mockUserRepository, times(1)).save(any(User.class));

        assertEquals("Felipe", response.firstName());
        assertEquals("Garcia", response.lastName());
    }

    @DisplayName("LogInUser: should call repository.findByUsername() exactly once when input is valid")
    @Test
    public void logInUserTest() {
        LogInRequest request = new LogInRequest("felipe99", "password123");

        User user = new User("felipe99", "hashedPassword",
                "Felipe", "Garcia",
                "jfelipe99@gmail.com",
                LocalDate.of(1999, 3, 23));

        when(mockUserRepository.findByUsername("felipe99")).thenReturn(
                java.util.Optional.of(user));


        when(mockPasswordEncoder.matches(request.password(), user.getPassword()))
                .thenReturn(true);

        sut.logInUser(request);

        verify(mockUserRepository, times(1)).findByUsername("felipe99");


    }


}
