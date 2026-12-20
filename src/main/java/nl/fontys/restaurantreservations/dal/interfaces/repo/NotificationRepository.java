package nl.fontys.restaurantreservations.dal.interfaces.repo;

import nl.fontys.restaurantreservations.bll.domains.NotificationDomain;
import nl.fontys.restaurantreservations.bll.enums.UserRole;

import java.util.List;

public interface NotificationRepository {
    public NotificationDomain save(NotificationDomain domain);

    public List<NotificationDomain> getAllByRecipientRole(UserRole role);
}
