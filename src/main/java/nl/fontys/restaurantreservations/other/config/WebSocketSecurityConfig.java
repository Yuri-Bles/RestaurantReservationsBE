package nl.fontys.restaurantreservations.other.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;
import org.springframework.security.authorization.AuthorizationManager;
import org.springframework.security.messaging.access.intercept.MessageMatcherDelegatingAuthorizationManager;

@Configuration
public class WebSocketSecurityConfig {

    @Bean
    AuthorizationManager<Message<?>> messageAuthorizationManager(
            MessageMatcherDelegatingAuthorizationManager.Builder messages) {

        messages
                // Require authentication to establish a STOMP connection
                .nullDestMatcher().authenticated()

                // Only employees and admins can subscribe to this topic
                .simpSubscribeDestMatchers("/topic/notifications/employees")
                .hasAnyRole("EMPLOYEE", "ADMIN")

                // Only employees and admins can send application messages
                .simpDestMatchers("/app/**")
                .hasAnyRole("EMPLOYEE", "ADMIN")

                // Reject everything else
                .anyMessage().denyAll();

        return messages.build();
    }
}
