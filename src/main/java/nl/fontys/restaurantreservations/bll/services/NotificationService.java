package nl.fontys.restaurantreservations.bll.services;

import nl.fontys.restaurantreservations.bll.domains.NotificationDomain;
import nl.fontys.restaurantreservations.bll.domains.UserDomain;
import nl.fontys.restaurantreservations.bll.enums.UserRole;
import nl.fontys.restaurantreservations.bll.exceptions.InvalidCredentialsException;
import nl.fontys.restaurantreservations.dal.interfaces.repo.NotificationRepository;
import nl.fontys.restaurantreservations.dal.interfaces.repo.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService
{
    private final NotificationRepository repo;

    private final UserRepository userRepository;

    public NotificationService(NotificationRepository repo, UserRepository userRepository) {
        this.repo = repo;
        this.userRepository = userRepository;
    }

    public NotificationDomain sendNotification(
            Long senderId, Long recipientId, UserRole recipientRole, String message
    ) {
        LocalDateTime now = LocalDateTime.now();
        UserDomain sender = userRepository.findById(senderId).orElseThrow(() ->
                new InvalidCredentialsException("Id is incorrect."));
        NotificationDomain domain = new NotificationDomain(sender.getId(), recipientId, recipientRole, message, now);

        NotificationDomain repoDomain = repo.save(domain);
        repoDomain.setSenderName(sender.getName());

        return repoDomain;
    }

    public List<NotificationDomain> getAllNotificationsByUserId(Long userId) {
        UserDomain sender = userRepository.findById(userId).orElseThrow(() ->
                new InvalidCredentialsException("Id is incorrect."));

        List<NotificationDomain> domains = repo.getAllByRecipientRole(sender.getRole());
        for (NotificationDomain domain : domains) {
            domain.setSenderName(sender.getName());
        }

        return domains;
    }
}
