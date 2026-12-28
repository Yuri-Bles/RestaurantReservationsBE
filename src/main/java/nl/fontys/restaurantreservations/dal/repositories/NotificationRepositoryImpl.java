package nl.fontys.restaurantreservations.dal.repositories;

import nl.fontys.restaurantreservations.bll.domains.NotificationDomain;
import nl.fontys.restaurantreservations.bll.enums.UserRole;
import nl.fontys.restaurantreservations.dal.entities.NotificationEntity;
import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPANotificationRepository;
import nl.fontys.restaurantreservations.dal.interfaces.repo.NotificationRepository;
import nl.fontys.restaurantreservations.dal.mappers.NotificationDomainEntityMapper;

import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public class NotificationRepositoryImpl implements NotificationRepository {

    private final JPANotificationRepository jpaRepository;

    private final NotificationDomainEntityMapper mapper;

    public NotificationRepositoryImpl(
            JPANotificationRepository jpaRepository,
            NotificationDomainEntityMapper mapper
    ) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    public NotificationDomain save(NotificationDomain domain) {
        NotificationEntity entity = mapper.toEntity(domain);
        entity = jpaRepository.save(entity);
        return mapper.toDomain(entity);
    }

    public List<NotificationDomain> getAllByRecipientRole(UserRole role) {
        List<NotificationEntity> entities = jpaRepository.getAllByRecipientRole(role);
        return mapper.listToDomain(entities);
    }
}
