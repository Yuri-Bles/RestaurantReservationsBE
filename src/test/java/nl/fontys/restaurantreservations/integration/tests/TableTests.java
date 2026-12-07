package nl.fontys.restaurantreservations.integration.tests;

import jakarta.transaction.Transactional;
import nl.fontys.restaurantreservations.api.controllers.TableController;
import nl.fontys.restaurantreservations.api.dtos.ApiMessage;
import nl.fontys.restaurantreservations.api.dtos.TableDTO;
import nl.fontys.restaurantreservations.api.dtos.requests.table.CreateTableRequest;
import nl.fontys.restaurantreservations.api.dtos.requests.table.DeleteTableRequest;
import nl.fontys.restaurantreservations.api.dtos.requests.table.UpdateTableRequest;
import nl.fontys.restaurantreservations.api.mappers.TableDomainDTOMapper;
import nl.fontys.restaurantreservations.bll.domains.TableDomain;
import nl.fontys.restaurantreservations.bll.enums.TableStatus;
import nl.fontys.restaurantreservations.bll.services.ResponseEntityCreator;
import nl.fontys.restaurantreservations.bll.services.TableService;
import nl.fontys.restaurantreservations.dal.entities.TableEntity;
import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPATableRepository;
import nl.fontys.restaurantreservations.dal.mappers.TableDomainEntityMapper;
import nl.fontys.restaurantreservations.dal.repositories.TableRepositoryImpl;
import nl.fontys.restaurantreservations.integration.seeders.TableSeeder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class TableTests
{
    @Autowired
    private JPATableRepository repo;

    @Autowired
    private TableSeeder seeder;

    private final TableDomainDTOMapper apiMapper = new TableDomainDTOMapper();
    private final TableDomainEntityMapper dalMapper = new TableDomainEntityMapper();
    private TableController controller;

    @BeforeEach
    void setUp() {
        TableRepositoryImpl repository = new TableRepositoryImpl(repo, dalMapper);
        TableService service = new TableService(repository);
        controller = new TableController(service);

        seeder.seed();
        repo.flush();
    }

    @Test
    void getAllActiveTables() {
        // Arrange
        List<TableDTO> dtos = new ArrayList<>();
        dtos.add(new TableDTO("S01", 4, TableStatus.ACTIVE));
        dtos.add(new TableDTO("S02", 6, TableStatus.ACTIVE));
        dtos.add(new TableDTO("S07", 10, TableStatus.ACTIVE));
        dtos.add(new TableDTO("S08", 8, TableStatus.ACTIVE));

        ResponseEntity<ApiMessage> expected = ResponseEntityCreator.returnResponseEntity(
                200,
                "Got tables successfully",
                dtos
        );

        // Act
        ResponseEntity<?> response = controller.getAllActiveTables();

        // Assert
        assertEquals(expected, response);
    }

    @Test
    void getAllExistingTables() {
        // Arrange
        List<TableDTO> dtos = new ArrayList<>();
        dtos.add(new TableDTO("S01", 4, TableStatus.ACTIVE));
        dtos.add(new TableDTO("S02", 6, TableStatus.ACTIVE));
        dtos.add(new TableDTO("S07", 10, TableStatus.ACTIVE));
        dtos.add(new TableDTO("S08", 8, TableStatus.ACTIVE));
        dtos.add(new TableDTO("S03", 4, TableStatus.INACTIVE));
        dtos.add(new TableDTO("S04", 6, TableStatus.INACTIVE));

        ResponseEntity<ApiMessage> expected = ResponseEntityCreator.returnResponseEntity(
                200,
                "Got tables successfully",
                dtos
        );

        // Act
        ResponseEntity<?> response = controller.getAllExistingTables();

        // Assert
        assertEquals(expected, response);
    }

    @Test
    void createTable() {
        // Arrange
        CreateTableRequest request = new CreateTableRequest("T01", 4, TableStatus.ACTIVE);
        ResponseEntity<?> expected = ResponseEntityCreator.returnResponseEntity(
                201,
                "Table successfully created."
        );

        // Act
        ResponseEntity<?> response = controller.createTable(request);

        // Assert
        assertEquals(expected, response);
    }

    @Test
    void updateTable() {
        // Arrange
        UpdateTableRequest request = new UpdateTableRequest("S01", "T02",4, TableStatus.INACTIVE);
        ResponseEntity<?> expected = ResponseEntityCreator.returnResponseEntity(
                200,
                "Table successfully updated."
        );

        // Act
        ResponseEntity<?> response = controller.updateTable(request);

        // Assert
        assertEquals(expected, response);
    }

    @Test
    void deleteTable() {
        // Arrange
        DeleteTableRequest request = new DeleteTableRequest("S01");
        ResponseEntity<?> expected = ResponseEntityCreator.returnResponseEntity(
                200,
                "Table successfully removed."
        );

        // Act
        ResponseEntity<?> response = controller.deleteTable(request);

        // Assert
        assertEquals(expected, response);
    }
}