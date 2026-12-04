package nl.fontys.restaurantreservations.integration;

import nl.fontys.restaurantreservations.api.controllers.UserController;
import nl.fontys.restaurantreservations.api.dtos.ApiMessage;
import nl.fontys.restaurantreservations.api.dtos.requests.user.CreateUserRequest;
import nl.fontys.restaurantreservations.api.mappers.UserDomainDTOMapper;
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
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.jwt.JwtEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
}