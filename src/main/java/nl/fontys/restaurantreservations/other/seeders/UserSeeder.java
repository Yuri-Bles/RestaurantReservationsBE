package nl.fontys.restaurantreservations.other.seeders;

import nl.fontys.restaurantreservations.bll.enums.UserRole;
import nl.fontys.restaurantreservations.bll.services.PasswordService;
import nl.fontys.restaurantreservations.dal.entities.UserEntity;
import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPAUserRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserSeeder {

    private final JPAUserRepository repo;

    private final PasswordService ps = new PasswordService();

    public UserSeeder(JPAUserRepository repo) {
        this.repo = repo;
    }

    public void seed() {
        String password = ps.hash("TestPassword");

        List<UserEntity> entities = new ArrayList<>();

        entities.add(new UserEntity("TestEmail@gmail.com", "Test Name", password, UserRole.ADMIN));
        entities.add(new UserEntity("TestEmail2@gmail.com", "Test Name 2", password, UserRole.EMPLOYEE));
        entities.add(new UserEntity("TestEmail3@gmail.com", "Test Name 3", password, UserRole.EMPLOYEE));
        entities.add(new UserEntity("TestEmail4@gmail.com", "Test Name 4", password, UserRole.EMPLOYEE));
        entities.add(new UserEntity("TestEmail5@gmail.com", "Test Name 5", password, UserRole.CUSTOMER));
        entities.add(new UserEntity("TestEmail6@gmail.com", "Test Name 6", password, UserRole.CUSTOMER));
        entities.add(new UserEntity("TestEmail7@gmail.com", "Test Name 7", password, UserRole.CUSTOMER));
        entities.add(new UserEntity("TestEmail8@gmail.com", "Test Name 8", password, UserRole.CUSTOMER));
        entities.add(new UserEntity("TestEmail9@gmail.com", "Test Name 9", password, UserRole.CUSTOMER));

        for (UserEntity entity : entities) {
            repo.save(entity);
        }
    }
}
