package nl.fontys.restaurantreservations.services.notification;

import nl.fontys.restaurantreservations.api.mappers.NotificationDomainDTOMapper;
import nl.fontys.restaurantreservations.bll.domains.NotificationDomain;
import nl.fontys.restaurantreservations.bll.domains.TableDomain;
import nl.fontys.restaurantreservations.bll.enums.UserRole;
import nl.fontys.restaurantreservations.bll.services.NotificationService;
import nl.fontys.restaurantreservations.dal.repositories.NotificationRepositoryImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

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

    @InjectMocks
    private NotificationService service;

    NotificationDomainDTOMapper mapper = new NotificationDomainDTOMapper();

    @Test
    void sendNotification_shouldReturnAndSaveNotification() {
        // Arrange
        ArgumentCaptor<NotificationDomain> captor = ArgumentCaptor.forClass(NotificationDomain.class);

        Long senderId = 1L;
        Long recipientId = null;
        UserRole recipientRole = UserRole.EMPLOYEE;
        String message = "Table T05 has been removed by user 1";

        when(repo.save(any(NotificationDomain.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        NotificationDomain domain = service.sendNotification(senderId, recipientId, recipientRole, message);

        // Assert
        verify(repo).save(captor.capture());

        assertEquals(senderId, domain.getSenderId());
        assertEquals(recipientId, domain.getRecipientId());
        assertEquals(recipientRole, domain.getRecipientRole());
        assertEquals(message, domain.getMessage());
        assertNotNull(domain.getCreatedAt());
    }
}