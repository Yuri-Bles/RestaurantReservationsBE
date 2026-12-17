package nl.fontys.restaurantreservations.dal.repositories;

import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPANotificationRepository;
import nl.fontys.restaurantreservations.dal.interfaces.repo.NotificationRepository;
import nl.fontys.restaurantreservations.dal.mappers.TableDomainEntityMapper;

import org.springframework.stereotype.Repository;


@Repository
public class NotificationRepositoryImpl implements NotificationRepository {

    private final JPANotificationRepository jpaRepository;

    private final TableDomainEntityMapper mapper;

    public NotificationRepositoryImpl(
            JPANotificationRepository jpaRepository,
            TableDomainEntityMapper mapper
    ) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
}
