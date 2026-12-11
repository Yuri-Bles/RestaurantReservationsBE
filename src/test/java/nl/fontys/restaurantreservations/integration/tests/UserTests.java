package nl.fontys.restaurantreservations.integration.tests;

import jakarta.transaction.Transactional;
import nl.fontys.restaurantreservations.bll.domains.UserDomain;
import nl.fontys.restaurantreservations.bll.enums.UserRole;
import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPAUserRepository;
import nl.fontys.restaurantreservations.integration.seeders.UserSeeder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MediaType;
import org.junit.jupiter.api.Test;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
@Transactional
class UserTests
{
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JPAUserRepository repo;

    @Autowired
    private UserSeeder seeder;

    private final static int BCRYPT_COST = 12;
    private UserDomain user;

    @BeforeEach
    void setUp() {
        seeder.seed();
        repo.flush();

        String hashedPassword = BCrypt.hashpw("TestPassword", BCrypt.gensalt(BCRYPT_COST));
        user = new UserDomain(1L, "TestEmail2@gmail.com", "Test Name", hashedPassword, UserRole.EMPLOYEE);
    }

    @Test
    void getCurrentUser() throws Exception {
        // Arrange

        // Act & Assert
        mockMvc.perform(get("/apiv1/users/me")
                        .with(jwt().jwt(token ->
                                        token.subject(user.getId().toString()))
                                .authorities(new SimpleGrantedAuthority("ROLE_EMPLOYEE")))
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON)))
                .andExpect(status().isOk());
    }

    @Test
    void createUser() throws Exception {
        // Arrange
        String request = """
        {
            "email": "TestEmail10@gmail.com",
            "name": "Test Name 10",
            "password": "TestPassword"
        }
        """;

        // Act & Assert
        mockMvc.perform(post("/apiv1/users")
                        .with(jwt().jwt(token ->
                                        token.subject(user.getId().toString()))
                                .authorities(new SimpleGrantedAuthority("ROLE_EMPLOYEE")))
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                        .content(request))
                .andExpect(status().isCreated());
    }

    @Test
    void login() throws Exception {
        // Arrange
        String request = """
        {
            "email": "TestEmail5@gmail.com",
            "password": "TestPassword"
        }
        """;

        // Act & Assert
        mockMvc.perform(post("/apiv1/users/login")
                        .with(jwt().jwt(token ->
                                        token.subject(user.getId().toString()))
                                .authorities(new SimpleGrantedAuthority("ROLE_EMPLOYEE")))
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                        .content(request))
                .andExpect(status().isOk());
    }
}