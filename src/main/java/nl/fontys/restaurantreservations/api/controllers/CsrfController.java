
package nl.fontys.restaurantreservations.api.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CsrfController {

    @GetMapping("/apiv1/csrf")
    public ResponseEntity<Void> getCsrfToken() {
        return ResponseEntity.noContent().build();
    }
}
