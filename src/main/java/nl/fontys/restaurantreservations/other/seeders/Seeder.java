package nl.fontys.restaurantreservations.other.seeders;

import jakarta.annotation.PreDestroy;
import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPANotificationRepository;
import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPATableRepository;
import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPAUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile({"e2e", "test"})
public class Seeder implements CommandLineRunner {

    private final JPAUserRepository userRepository;

    private final UserSeeder userSeeder;

    private final JPATableRepository tableRepository;

    private final TableSeeder tableSeeder;

    private final JPANotificationRepository notificationRepository;

    private final NotificationSeeder notificationSeeder;

    public Seeder(
            JPAUserRepository userRepository,
            JPATableRepository tableRepository,
            JPANotificationRepository notificationRepository
    ) {
        this.userRepository = userRepository;
        this.userSeeder = new UserSeeder(userRepository);
        this.tableRepository = tableRepository;
        this.tableSeeder = new TableSeeder(tableRepository);
        this.notificationRepository = notificationRepository;
        this.notificationSeeder = new NotificationSeeder(notificationRepository);
    }

    @Override
    public void run(String... args) {
        userSeeder.seed();
        tableSeeder.seed();
        notificationSeeder.seed();
    }

    @PreDestroy
    public void cleanup() {
        tableRepository.deleteAll();
        userRepository.deleteAll();
        notificationRepository.deleteAll();
    }
}
