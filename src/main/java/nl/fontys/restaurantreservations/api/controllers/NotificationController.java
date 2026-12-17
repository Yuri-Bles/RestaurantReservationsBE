package nl.fontys.restaurantreservations.api.controllers;

import nl.fontys.restaurantreservations.bll.services.NotificationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/apiv1/notifications")
public class NotificationController
{
    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }
}
