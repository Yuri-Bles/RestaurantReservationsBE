package nl.fontys.restaurantreservations.integration.tests;

import jakarta.transaction.Transactional;
import nl.fontys.restaurantreservations.api.controllers.TableController;
import nl.fontys.restaurantreservations.api.dtos.ApiMessage;
import nl.fontys.restaurantreservations.api.dtos.TableDTO;
import nl.fontys.restaurantreservations.api.dtos.requests.table.CreateTableRequest;
import nl.fontys.restaurantreservations.api.dtos.requests.table.DeleteTableRequest;
import nl.fontys.restaurantreservations.api.dtos.requests.table.UpdateTableRequest;
import nl.fontys.restaurantreservations.bll.domains.UserDomain;
import nl.fontys.restaurantreservations.bll.enums.TableStatus;
import nl.fontys.restaurantreservations.bll.enums.UserRole;
import nl.fontys.restaurantreservations.bll.services.ResponseEntityCreator;
import nl.fontys.restaurantreservations.bll.services.TableService;
import nl.fontys.restaurantreservations.dal.interfaces.jpa.JPATableRepository;
import nl.fontys.restaurantreservations.dal.mappers.TableDomainEntityMapper;
import nl.fontys.restaurantreservations.dal.repositories.TableRepositoryImpl;
import nl.fontys.restaurantreservations.integration.seeders.TableSeeder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MediaType;
import org.junit.jupiter.api.Test;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
@Transactional
class TableTests
{
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JPATableRepository repo;

    @Autowired
    private TableSeeder seeder;

    private final TableDomainEntityMapper dalMapper = new TableDomainEntityMapper();
    private TableController controller;

    private static final int BCRYPT_COST = 12;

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
    void createTable() throws Exception {
        // Arrange
        String hashedPassword = BCrypt.hashpw("TestPassword", BCrypt.gensalt(BCRYPT_COST));
        UserDomain user = new UserDomain(1L, "TestEmail2@gmail.com", "Test Name", hashedPassword, UserRole.EMPLOYEE);

        String request = """
        {
            "tableNumber": "T01",
            "capacity": 4,
            "status": "%s"
        }
        """.formatted(TableStatus.ACTIVE);

        // Act & Assert
        mockMvc.perform(post("/apiv1/tables")
                        .with(jwt().jwt(token ->
                                token.subject(user.getId().toString()))
                                        .authorities(new SimpleGrantedAuthority("ROLE_EMPLOYEE")))
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                        .content(request))
                .andExpect(status().isCreated());
    }

    @Test
    void updateTable() throws Exception {
        // Arrange
        String hashedPassword = BCrypt.hashpw("TestPassword", BCrypt.gensalt(BCRYPT_COST));
        UserDomain user = new UserDomain(1L, "TestEmail2@gmail.com", "Test Name", hashedPassword, UserRole.EMPLOYEE);

        String request = """
        {
            "oldTableNumber": "S01",
            "newTableNumber": "T02",
            "capacity": 4,
            "status": "%s"
        }
        """.formatted(TableStatus.ACTIVE);

        // Act & Assert
        mockMvc.perform(put("/apiv1/tables")
                        .with(jwt().jwt(token ->
                                        token.subject(user.getId().toString()))
                                .authorities(new SimpleGrantedAuthority("ROLE_EMPLOYEE")))
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                        .content(request))
                .andExpect(status().isOk());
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