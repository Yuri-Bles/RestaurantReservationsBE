package nl.fontys.restaurantreservations.services.notification;

import nl.fontys.restaurantreservations.bll.domains.NotificationDomain;
import nl.fontys.restaurantreservations.bll.domains.UserDomain;
import nl.fontys.restaurantreservations.bll.enums.UserRole;
import nl.fontys.restaurantreservations.bll.exceptions.InvalidCredentialsException;
import nl.fontys.restaurantreservations.bll.services.NotificationService;
import nl.fontys.restaurantreservations.dal.entities.NotificationEntity;
import nl.fontys.restaurantreservations.dal.interfaces.repo.UserRepository;
import nl.fontys.restaurantreservations.dal.mappers.NotificationDomainEntityMapper;
import nl.fontys.restaurantreservations.dal.repositories.NotificationRepositoryImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class GetAllNotificationsByUserIdTest
{
    @Mock
    private NotificationRepositoryImpl repo;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private NotificationService service;

    NotificationDomainEntityMapper mapper = new NotificationDomainEntityMapper();

    @Test
    void getAllNotificationsByUserId_shouldReturnAllNotifications() {
        // Arrange
        Long userId = 2L;
        UserDomain userDomain = new UserDomain(2L, "TestEmail2@gmail.com", "Test Name 2", "Password", UserRole.EMPLOYEE);

        List<NotificationEntity> entities = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();

        entities.add(new NotificationEntity(5L, 33L, null, UserRole.EMPLOYEE, "Notification", now));
        entities.add(new NotificationEntity(6L, 5L, null, UserRole.EMPLOYEE, "Notification", now));

        List<NotificationDomain> expected = mapper.listToDomain(entities);

        when(userRepository.findById(any(Long.class)))
                .thenReturn(Optional.of(userDomain));

        when(repo.getAllByRecipientRole(any(UserRole.class)))
                .thenReturn(expected);

        // Act
        List<NotificationDomain> actual = service.getAllNotificationsByUserId(userId);

        // Assert
        assertEquals(expected, actual);
    }

    @Test
    void getAllNotificationsByUserId_shouldThrowInvalidCredentials() {
        // Arrange
        Long userId = 2L;

        when(userRepository.findById(any(Long.class)))
                .thenReturn(Optional.empty());

        // Act & Assert
        InvalidCredentialsException exception = assertThrows(
                InvalidCredentialsException.class,
                () -> service.getAllNotificationsByUserId(userId)
        );
    }
}