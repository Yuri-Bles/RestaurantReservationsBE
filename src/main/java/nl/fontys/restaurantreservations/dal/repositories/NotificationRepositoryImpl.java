package nl.fontys.restaurantreservations.dal.repositories;

import nl.fontys.restaurantreservations.bll.domains.NotificationDomain;
import nl.fontys.restaurantreservations.bll.domains.TableDomain;
import nl.fontys.restaurantreservations.dal.entities.NotificationEntity;
import nl.fontys.restaurantreservations.dal.entities.TableEntity;
import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPANotificationRepository;
import nl.fontys.restaurantreservations.dal.interfaces.repo.NotificationRepository;
import nl.fontys.restaurantreservations.dal.mappers.NotificationDomainEntityMapper;

import org.springframework.stereotype.Repository;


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
}
