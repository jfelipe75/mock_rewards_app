package com.rewardsapp.catalog;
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
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class CatalogServiceTest {
    private CatalogRepository mockRepo;
    private CatalogService sut;

    @BeforeEach
    void setUp() {
        this.mockRepo = mock(CatalogRepository.class);
        this.sut = new CatalogService(mockRepo);
    }

    @Test
    public void getCatalogTest() {
        when(mockRepo.findAll()).thenReturn(List.of(
                new Catalog("Item 1",10.0),
                new Catalog("Item 2", 20.0)
        ));
        List<Catalog> catalog = sut.getCatalog();
        verify(mockRepo, times(1)).findAll();
    }
}
