package nl.fontys.restaurantreservations.integration.tests;

import nl.fontys.restaurantreservations.api.controllers.CsrfController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@ExtendWith(MockitoExtension.class)
class CsrfTests {

    private CsrfController controller;

    @BeforeEach
    void setUp() {
        controller = new CsrfController();
    }

    @Test
    void getCsrfToken() {

        // Arrange
        ResponseEntity<Void> expected =
                ResponseEntity.noContent().build();

        // Act
        ResponseEntity<Void> response = controller.getCsrfToken();

        // Assert
        assertEquals(expected.getStatusCode(), response.getStatusCode());
        assertNull(response.getBody());
    }
}