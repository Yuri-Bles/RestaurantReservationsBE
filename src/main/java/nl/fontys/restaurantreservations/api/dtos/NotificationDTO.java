package nl.fontys.restaurantreservations.api.dtos;

import nl.fontys.restaurantreservations.bll.enums.UserRole;

import java.time.LocalDateTime;

public record NotificationDTO(
        Long id,
        Long senderId,
        Long recipientId,
        UserRole recipientRole,
        String message,
        LocalDateTime createdAt
) {
}
