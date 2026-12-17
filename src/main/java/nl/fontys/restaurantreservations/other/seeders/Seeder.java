package nl.fontys.restaurantreservations.other.seeders;

import jakarta.annotation.PreDestroy;
import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPATableRepository;
import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPAUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("e2e")
public class Seeder implements CommandLineRunner {

    private final JPAUserRepository userRepository;

    private final UserSeeder userSeeder;

    private final JPATableRepository tableRepository;

    private final TableSeeder tableSeeder;

    public Seeder(
            JPAUserRepository userRepository,
            JPATableRepository tableRepository
    ) {
        this.userRepository = userRepository;
        this.userSeeder = new UserSeeder(userRepository);
        this.tableRepository = tableRepository;
        this.tableSeeder = new TableSeeder(tableRepository);
    }

    @Override
    public void run(String... args) {
        userSeeder.seed();
        tableSeeder.seed();
    }

    @PreDestroy
    public void cleanup() {
        tableRepository.deleteAll();
        userRepository.deleteAll();
    }
}
