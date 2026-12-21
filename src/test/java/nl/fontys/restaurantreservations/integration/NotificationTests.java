package nl.fontys.restaurantreservations.integration;

import jakarta.transaction.Transactional;
import nl.fontys.restaurantreservations.bll.domains.UserDomain;
import nl.fontys.restaurantreservations.dal.entities.UserEntity;
import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPANotificationRepository;
import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPAUserRepository;
import nl.fontys.restaurantreservations.dal.mappers.UserDomainEntityMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
@Transactional
class NotificationTests
{
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JPANotificationRepository repo;

    @Autowired
    private JPAUserRepository userRepository;

    private final UserDomainEntityMapper userMapper = new UserDomainEntityMapper();

    private static final int BCRYPT_COST = 12;
    private UserDomain user;

    @BeforeEach
    void setUp() {
        repo.flush();

        UserEntity entity = userRepository.findByEmail("TestEmail2@gmail.com")
                .orElseThrow(() -> new RuntimeException("Test user not found"));

        user = userMapper.toDomain(entity);
    }

    @Test
    void getAllNotificationsByUserId() throws Exception {
        // Arrange

        // Act & Assert
        mockMvc.perform(get("/apiv1/notifications/6")
                .with(jwt().jwt(token ->
                                token.subject(user.getId().toString()))
                        .authorities(new SimpleGrantedAuthority("ROLE_EMPLOYEE")))
                .contentType(String.valueOf(MediaType.APPLICATION_JSON)))
                .andExpect(status().isOk());
    }
}