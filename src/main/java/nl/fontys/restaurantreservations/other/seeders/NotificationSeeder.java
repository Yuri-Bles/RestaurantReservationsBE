package nl.fontys.restaurantreservations.other.seeders;

import nl.fontys.restaurantreservations.bll.enums.UserRole;
import nl.fontys.restaurantreservations.dal.entities.NotificationEntity;
import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPANotificationRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class NotificationSeeder {

    private final JPANotificationRepository repo;

    public NotificationSeeder(JPANotificationRepository repo) {
        this.repo = repo;
    }

    public void seed() {
        List<NotificationEntity> entities = new ArrayList<>();

        LocalDateTime now = LocalDateTime.now();

        entities.add(new NotificationEntity(1L, 2L, 3L, null, "Notification", now));
        entities.add(new NotificationEntity(2L, 19L, 7L, null, "Notification", now));
        entities.add(new NotificationEntity(3L, 24L, 12L, null, "Notification", now));
        entities.add(new NotificationEntity(4L, 753L, 33L, null, "Notification", now));
        entities.add(new NotificationEntity(5L, 33L, null, UserRole.EMPLOYEE, "Notification", now));
        entities.add(new NotificationEntity(6L, 5L, null, UserRole.EMPLOYEE, "Notification", now));
        entities.add(new NotificationEntity(7L, 11L, null, UserRole.CUSTOMER, "Notification", now));
        entities.add(new NotificationEntity(8L, 12L, null, UserRole.ADMIN, "Notification", now));

        for (NotificationEntity entity : entities) {
            repo.save(entity);
        }
    }
}
