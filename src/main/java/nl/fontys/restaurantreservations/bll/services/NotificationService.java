package nl.fontys.restaurantreservations.bll.services;

import nl.fontys.restaurantreservations.bll.domains.NotificationDomain;
import nl.fontys.restaurantreservations.bll.enums.UserRole;
import nl.fontys.restaurantreservations.dal.interfaces.repo.NotificationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class NotificationService
{
    private final NotificationRepository repo;

    public NotificationService(NotificationRepository repo) {
        this.repo = repo;
    }

    public NotificationDomain sendNotification(
            Long senderId, Long recipientId, UserRole recipientRole, String message
    ) {
        LocalDateTime now = LocalDateTime.now();
        NotificationDomain domain = new NotificationDomain(senderId, recipientId, recipientRole, message, now);
        return repo.save(domain);
    }
}
