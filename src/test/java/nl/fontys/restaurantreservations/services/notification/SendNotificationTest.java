package nl.fontys.restaurantreservations.services.notification;

import nl.fontys.restaurantreservations.api.mappers.NotificationDomainDTOMapper;
import nl.fontys.restaurantreservations.bll.domains.NotificationDomain;
import nl.fontys.restaurantreservations.bll.domains.UserDomain;
import nl.fontys.restaurantreservations.bll.enums.UserRole;
import nl.fontys.restaurantreservations.bll.services.NotificationService;
import nl.fontys.restaurantreservations.dal.interfaces.repo.UserRepository;
import nl.fontys.restaurantreservations.dal.repositories.NotificationRepositoryImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class SendNotificationTest
{
    @Mock
    private NotificationRepositoryImpl repo;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private NotificationService service;

    NotificationDomainDTOMapper mapper = new NotificationDomainDTOMapper();

    @Test
    void sendNotification_shouldReturnAndSaveNotification() {
        // Arrange
        ArgumentCaptor<NotificationDomain> captor = ArgumentCaptor.forClass(NotificationDomain.class);
        UserDomain userDomain = new UserDomain(2L, "TestEmail2@gmail.com", "Test Name 2", "Password", UserRole.EMPLOYEE);

        Long recipientId = null;
        UserRole recipientRole = UserRole.EMPLOYEE;
        String message = "Table T05 has been removed by user 1";

        when(repo.save(any(NotificationDomain.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        when(userRepository.findById(any(Long.class)))
                .thenReturn(Optional.of(userDomain));

        // Act
        NotificationDomain domain = service.sendNotification(userDomain.getId(), recipientId, recipientRole, message);

        // Assert
        verify(repo).save(captor.capture());

        assertEquals(userDomain.getId(), domain.getSenderId());
        assertEquals(recipientId, domain.getRecipientId());
        assertEquals(recipientRole, domain.getRecipientRole());
        assertEquals(message, domain.getMessage());
        assertNotNull(domain.getCreatedAt());
    }
}