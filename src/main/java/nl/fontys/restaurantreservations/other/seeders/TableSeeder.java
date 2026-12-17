package nl.fontys.restaurantreservations.other.seeders;

import nl.fontys.restaurantreservations.bll.enums.TableStatus;
import nl.fontys.restaurantreservations.dal.entities.TableEntity;
import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPATableRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TableSeeder {

    private final JPATableRepository repo;

    public TableSeeder(JPATableRepository repo) {
        this.repo = repo;
    }

    public void seed() {
        List<TableEntity> entities = new ArrayList<>();

        entities.add(new TableEntity("S01", 4, TableStatus.ACTIVE));
        entities.add(new TableEntity("S02", 6, TableStatus.ACTIVE));
        entities.add(new TableEntity("S03", 4, TableStatus.INACTIVE));
        entities.add(new TableEntity("S04", 6, TableStatus.INACTIVE));
        entities.add(new TableEntity("S05", 4, TableStatus.REMOVED));
        entities.add(new TableEntity("S06", 8, TableStatus.REMOVED));
        entities.add(new TableEntity("S07", 10, TableStatus.ACTIVE));
        entities.add(new TableEntity("S08", 8, TableStatus.ACTIVE));
        entities.add(new TableEntity("S09", 4, TableStatus.REMOVED));

        for (TableEntity entity : entities) {
            repo.save(entity);
        }
    }
}
