package nl.fontys.restaurantreservations.dal.interfaces.jpa;

import nl.fontys.restaurantreservations.bll.enums.UserRole;
import nl.fontys.restaurantreservations.dal.entities.NotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JPANotificationRepository extends JpaRepository<NotificationEntity, Long> {
    public List<NotificationEntity> getAllByRecipientRole(UserRole role);
}
