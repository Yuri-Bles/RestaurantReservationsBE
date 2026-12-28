package nl.fontys.restaurantreservations.dal.mappers;

import nl.fontys.restaurantreservations.bll.domains.NotificationDomain;
import nl.fontys.restaurantreservations.dal.entities.NotificationEntity;

import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class NotificationDomainEntityMapper {
    public NotificationDomain toDomain(NotificationEntity entity) {
        return new NotificationDomain(
                entity.getId(),
                entity.getSenderId(),
                entity.getRecipientId(),
                entity.getRecipientRole(),
                entity.getMessage(),
                entity.getCreatedAt()
        );
    }

    public List<NotificationDomain> listToDomain(List<NotificationEntity> entities) {
        List<NotificationDomain> domains = new java.util.ArrayList<>(Collections.emptyList());
        for (NotificationEntity entity : entities)
        {
            domains.add(toDomain(entity));
        }
        return domains;
    }

    public NotificationEntity toEntity(NotificationDomain domain) {
        return new NotificationEntity(
                domain.getId(),
                domain.getSenderId(),
                domain.getRecipientId(),
                domain.getRecipientRole(),
                domain.getMessage(),
                domain.getCreatedAt()
        );
    }

    public List<NotificationEntity> listToEntity(List<NotificationDomain> domains) {
        List<NotificationEntity> entities = new java.util.ArrayList<>(Collections.emptyList());
        for (NotificationDomain domain : domains)
        {
            entities.add(toEntity(domain));
        }
        return entities;
    }
}
