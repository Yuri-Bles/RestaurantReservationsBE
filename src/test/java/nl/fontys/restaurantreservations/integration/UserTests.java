package nl.fontys.restaurantreservations.integration;

import nl.fontys.restaurantreservations.api.controllers.UserController;
import nl.fontys.restaurantreservations.api.dtos.ApiMessage;
import nl.fontys.restaurantreservations.api.dtos.requests.user.CreateUserRequest;
import nl.fontys.restaurantreservations.api.dtos.requests.user.LoginRequest;
import nl.fontys.restaurantreservations.api.mappers.UserDomainDTOMapper;
import nl.fontys.restaurantreservations.bll.domains.UserDomain;
import nl.fontys.restaurantreservations.bll.enums.UserRole;
import nl.fontys.restaurantreservations.bll.services.JwtService;
import nl.fontys.restaurantreservations.bll.services.ResponseEntityCreator;
import nl.fontys.restaurantreservations.bll.services.UserService;
import nl.fontys.restaurantreservations.dal.entities.UserEntity;
import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPAUserRepository;
import nl.fontys.restaurantreservations.dal.mappers.UserDomainEntityMapper;
import nl.fontys.restaurantreservations.dal.repositories.UserRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mindrot.jbcrypt.BCrypt;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserTests
{
    @Mock
    private JPAUserRepository repo;

    @Mock
    private JwtEncoder jwtEncoder;

    @InjectMocks
    private JwtService jwtService;

    private final UserDomainDTOMapper apiMapper = new UserDomainDTOMapper();
    private final UserDomainEntityMapper dalMapper = new UserDomainEntityMapper();
    private UserController controller;

    @BeforeEach
    void setUp() {
        UserRepositoryImpl repo = new UserRepositoryImpl(this.repo, dalMapper);
        UserService service = new UserService(repo, jwtService);
        controller = new UserController(service);
    }

    @Test
    void getCurrentUser() {
        // Arrange
        Jwt jwt = Jwt.withTokenValue("test-token")
                .header("alg", "HS256")
                .subject("1")
                .build();

        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setEmail("TestEmailX@gmail.com");
        userEntity.setName("Test Name");
        userEntity.setPassword(BCrypt.hashpw("TestPassword", BCrypt.gensalt()));
        userEntity.setRole(UserRole.CUSTOMER);

        UserDomain userDomain = dalMapper.toDomain(userEntity);

        ResponseEntity<ApiMessage> expected = ResponseEntityCreator.returnResponseEntity(
                200,
                "Account gotten successfully",
                userDomain
        );

        when(repo.findById(any(Long.class)))
                .thenReturn(Optional.of(userEntity));

        // Act
        ResponseEntity<ApiMessage> response = controller.getCurrentUser(jwt);

        // Assert
        assert expected.getBody() != null && response.getBody() != null;

        assertEquals(expected.getStatusCode(), response.getStatusCode());
        assertEquals(expected.getBody().message(), response.getBody().message());
    }

    @Test
    void createUser() {
        // Arrange
        ArgumentCaptor<UserEntity> captor = ArgumentCaptor.forClass(UserEntity.class);
        CreateUserRequest request = new CreateUserRequest(
                "TestEmailX@gmail.com",
                "Test Name",
                "TestPassword"
        );
        ResponseEntity<ApiMessage> expected = ResponseEntityCreator.returnResponseEntity(
                201,
                "Account successfully created."
        );

        when(repo.findByEmail(any(String.class)))
                .thenReturn(Optional.empty());

        // Act
        ResponseEntity<ApiMessage> response = controller.createUser(request);

        // Assert
        verify(repo).save(captor.capture());
        assertEquals(expected, response);
    }

    @Test
    void login() {
        // Arrange
        LoginRequest request = new LoginRequest("TestEmailX@gmail.com", "TestPassword");

        UserEntity user = new UserEntity();
        user.setId(1L);
        user.setEmail("TestEmailX@gmail.com");
        user.setName("Test Name");
        user.setPassword(BCrypt.hashpw("TestPassword", BCrypt.gensalt()));
        user.setRole(UserRole.CUSTOMER);

        Jwt jwt = Jwt.withTokenValue("test-token")
                .header("alg", "HS256")
                .claim("sub", "1")
                .build();
        ResponseEntity<ApiMessage> expected = ResponseEntity
                .status(200)
                .body(new ApiMessage(200, "Logged in successfully", null));

        when(repo.findByEmail(any(String.class)))
                .thenReturn(Optional.of(user));

        when(jwtEncoder.encode(any(JwtEncoderParameters.class)))
                .thenReturn(jwt);

        // Act
        ResponseEntity<ApiMessage> response = controller.login(request);

        // Assert
        String cookie = response.getHeaders().getFirst(HttpHeaders.SET_COOKIE);

        assertEquals(expected.getStatusCode(), response.getStatusCode());
        assertEquals(expected.getBody(), response.getBody());
        assertNotNull(cookie);
        assertTrue(cookie.contains("jwt=test-token"));
    }
}