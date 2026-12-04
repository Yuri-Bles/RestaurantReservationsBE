package nl.fontys.restaurantreservations.integration;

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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TableTests
{
    @Mock
    private JPATableRepository repo;

    private final TableDomainDTOMapper apiMapper = new TableDomainDTOMapper();
    private final TableDomainEntityMapper dalMapper = new TableDomainEntityMapper();
    private TableController controller;

    @BeforeEach
    void setUp() {
        TableRepositoryImpl repository = new TableRepositoryImpl(repo, dalMapper);
        TableService service = new TableService(repository);
        controller = new TableController(service);
    }

    @Test
    void getAllActiveTables() {
        // Arrange
        TableEntity tableEntity1 = new TableEntity("T01", 4, TableStatus.ACTIVE);
        TableEntity tableEntity2 = new TableEntity("T02", 6, TableStatus.ACTIVE);
        TableEntity tableEntity3 = new TableEntity("T03", 6, TableStatus.ACTIVE);
        TableDomain tableDomain1 = dalMapper.toDomain(tableEntity1);
        TableDomain tableDomain2 = dalMapper.toDomain(tableEntity2);
        TableDomain tableDomain3 = dalMapper.toDomain(tableEntity3);
        TableDTO table1 = apiMapper.toDTO(tableDomain1);
        TableDTO table2 = apiMapper.toDTO(tableDomain2);
        TableDTO table3 = apiMapper.toDTO(tableDomain3);
        List<TableEntity> repoReturn = List.of(tableEntity1, tableEntity2, tableEntity3);
        List<TableDTO> dtos = List.of(table1, table2, table3);

        ResponseEntity<ApiMessage> expected = ResponseEntityCreator.returnResponseEntity(
                200,
                "Got tables successfully",
                dtos
        );

        when(repo.findAllByStatus(TableStatus.ACTIVE)).thenReturn(repoReturn);

        // Act
        ResponseEntity<?> response = controller.getAllActiveTables();

        // Assert
        assertEquals(expected, response);
    }

    @Test
    void getAllExistingTables() {
        // Arrange
        TableEntity tableEntity1 = new TableEntity("T01", 4, TableStatus.ACTIVE);
        TableEntity tableEntity2 = new TableEntity("T02", 6, TableStatus.ACTIVE);
        TableEntity tableEntity3 = new TableEntity("T03", 6, TableStatus.INACTIVE);
        TableDomain tableDomain1 = dalMapper.toDomain(tableEntity1);
        TableDomain tableDomain2 = dalMapper.toDomain(tableEntity2);
        TableDomain tableDomain3 = dalMapper.toDomain(tableEntity3);
        TableDTO table1 = apiMapper.toDTO(tableDomain1);
        TableDTO table2 = apiMapper.toDTO(tableDomain2);
        TableDTO table3 = apiMapper.toDTO(tableDomain3);
        List<TableEntity> repoReturnActive = List.of(tableEntity1, tableEntity2);
        List<TableEntity> repoReturnInactive = List.of(tableEntity3);
        List<TableDTO> dtos = List.of(table1, table2, table3);

        ResponseEntity<ApiMessage> expected = ResponseEntityCreator.returnResponseEntity(
                200,
                "Got tables successfully",
                dtos
        );

        when(repo.findAllByStatus(TableStatus.ACTIVE)).thenReturn(repoReturnActive);
        when(repo.findAllByStatus(TableStatus.INACTIVE)).thenReturn(repoReturnInactive);

        // Act
        ResponseEntity<?> response = controller.getAllExistingTables();

        // Assert
        assertEquals(expected, response);
    }

    @Test
    void createTable() {
        // Arrange
        CreateTableRequest request = new CreateTableRequest("T01", 4, TableStatus.ACTIVE);
        ArgumentCaptor<TableEntity> captor = ArgumentCaptor.forClass(TableEntity.class);
        ResponseEntity<?> expected = ResponseEntityCreator.returnResponseEntity(
                201,
                "Table successfully created."
        );

        when(repo.findByTableNumberAndStatus(any(String.class), any(TableStatus.class)))
                .thenReturn(Optional.empty());

        // Act
        ResponseEntity<?> response = controller.createTable(request);

        // Assert
        verify(repo).save(captor.capture());
        assertEquals(expected, response);
    }

    @Test
    void updateTable() {
        // Arrange
        UpdateTableRequest request = new UpdateTableRequest("T01", "T02",4, TableStatus.INACTIVE);
        ArgumentCaptor<TableEntity> captor = ArgumentCaptor.forClass(TableEntity.class);
        ResponseEntity<?> expected = ResponseEntityCreator.returnResponseEntity(
                200,
                "Table successfully updated."
        );

        when(repo.findByTableNumberAndStatus(any(String.class), any(TableStatus.class)))
                .thenReturn(Optional.of(new TableEntity("T01", 6, TableStatus.ACTIVE)));

        // Act
        ResponseEntity<?> response = controller.updateTable(request);

        // Assert
        verify(repo).save(captor.capture());
        assertEquals(expected, response);
    }

    @Test
    void deleteTable() {
        // Arrange
        DeleteTableRequest request = new DeleteTableRequest("T01");
        ArgumentCaptor<TableEntity> captor = ArgumentCaptor.forClass(TableEntity.class);
        ResponseEntity<?> expected = ResponseEntityCreator.returnResponseEntity(
                200,
                "Table successfully removed."
        );

        when(repo.findByTableNumberAndStatus(any(String.class), any(TableStatus.class)))
                .thenReturn(Optional.of(new TableEntity("T01", 6, TableStatus.ACTIVE)));

        // Act
        ResponseEntity<?> response = controller.deleteTable(request);

        // Assert
        verify(repo).save(captor.capture());
        assertEquals(expected, response);
    }
}