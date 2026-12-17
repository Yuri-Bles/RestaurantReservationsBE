package nl.fontys.restaurantreservations.bll.services;

import nl.fontys.restaurantreservations.dal.interfaces.repo.NotificationRepository;
import org.springframework.stereotype.Service;

@Service
public class NotificationService
{
    private final NotificationRepository repo;

    public NotificationService(NotificationRepository repo) {
        this.repo = repo;
    }
}
