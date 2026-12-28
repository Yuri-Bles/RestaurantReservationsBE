package nl.fontys.restaurantreservations.api.dtos.requests.notification;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import nl.fontys.restaurantreservations.bll.enums.UserRole;

public record SendNotificationRequest(
        @NotNull
        Long senderId,

        @NotNull
        UserRole recipientRole,

        @NotBlank
        String message
) {
}
