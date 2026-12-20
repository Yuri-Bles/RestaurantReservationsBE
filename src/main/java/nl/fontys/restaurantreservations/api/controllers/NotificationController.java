package nl.fontys.restaurantreservations.api.controllers;

import jakarta.validation.Valid;
import nl.fontys.restaurantreservations.api.dtos.NotificationDTO;
import nl.fontys.restaurantreservations.api.dtos.requests.notification.SendNotificationRequest;
import nl.fontys.restaurantreservations.api.mappers.NotificationDomainDTOMapper;
import nl.fontys.restaurantreservations.bll.domains.NotificationDomain;
import nl.fontys.restaurantreservations.bll.services.NotificationService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apiv1/notifications")
public class NotificationController
{
    private final NotificationService service;

    private final NotificationDomainDTOMapper mapper = new NotificationDomainDTOMapper();

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @MessageMapping("/notifications")
    @SendTo("/topic/notifications/employees")
    public NotificationDTO sendNotification(@Valid SendNotificationRequest request) {
        NotificationDomain domain = service.sendNotification(request.senderId(), null, request.recipientRole(), request.message());
        return mapper.toDTO(domain);
    }

    @GetMapping("/{:userId}")
    public List<NotificationDTO> getAllNotificationsByUserId(@PathVariable Long userId) {
        List<NotificationDomain> domains = service.getAllNotificationsByUserId(userId);
        return mapper.listToDTO(domains);
    }
}
