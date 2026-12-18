package nl.fontys.restaurantreservations.dal.interfaces.repo;

import nl.fontys.restaurantreservations.bll.domains.NotificationDomain;

public interface NotificationRepository {
    public NotificationDomain save(NotificationDomain domain);
}
