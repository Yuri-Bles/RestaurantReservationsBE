package nl.fontys.restaurantreservations.api.dtos.requests.notification;

import jakarta.validation.constraints.NotBlank;
import nl.fontys.restaurantreservations.bll.enums.UserRole;

public record SendNotificationRequest(
        @NotBlank
        Long senderId,

        @NotBlank
        UserRole recipientRole,

        @NotBlank
        String message
) {
}
