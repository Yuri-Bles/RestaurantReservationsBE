package nl.fontys.restaurantreservations.dal.interfaces.jpa;

import nl.fontys.restaurantreservations.dal.entities.NotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPANotificationRepository extends JpaRepository<NotificationEntity, Long> {

}
