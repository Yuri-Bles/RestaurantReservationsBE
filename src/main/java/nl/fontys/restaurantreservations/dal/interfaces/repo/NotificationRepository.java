package nl.fontys.restaurantreservations.dal.interfaces.repo;

import nl.fontys.restaurantreservations.bll.domains.NotificationDomain;
import nl.fontys.restaurantreservations.dal.entities.NotificationEntity;

public interface NotificationRepository {
    public NotificationDomain save(NotificationDomain domain);
}
