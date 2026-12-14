package nl.fontys.restaurantreservations.other.seeders;

import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPATableRepository;
import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPAUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("e2e")
public class Seeder implements CommandLineRunner {

    private final UserSeeder userSeeder;
    private final TableSeeder tableSeeder;

    public Seeder(
            JPAUserRepository userRepository,
            JPATableRepository tableRepository
    ) {
        this.userSeeder = new UserSeeder(userRepository);
        this.tableSeeder = new TableSeeder(tableRepository);
    }

    @Override
    public void run(String... args) {
        userSeeder.seed();
        tableSeeder.seed();
    }
}
