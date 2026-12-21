package nl.fontys.restaurantreservations.bll.domains;

import nl.fontys.restaurantreservations.bll.enums.UserRole;

import java.time.LocalDateTime;

public class NotificationDomain {

    private final Long id;

    private Long senderId;

    private String senderName;

    private Long recipientId;

    private UserRole recipientRole;

    private String message;

    private LocalDateTime createdAt;

    public NotificationDomain(Long id, Long senderId, Long recipientId, UserRole recipientRole, String message, LocalDateTime createdAt) {
        this.id = id;
        this.senderId = senderId;
        this.recipientId = recipientId;
        this.recipientRole = recipientRole;
        this.message = message;
        this.createdAt = createdAt;
    }

    public NotificationDomain(Long senderId, Long recipientId, UserRole recipientRole, String message, LocalDateTime createdAt) {
        this.id = null;
        this.senderId = senderId;
        this.recipientId = recipientId;
        this.recipientRole = recipientRole;
        this.message = message;
        this.createdAt = createdAt;
    }

    public NotificationDomain(
            Long id,
            Long senderId,
            String senderName,
            Long recipientId,
            UserRole recipientRole,
            String message,
            LocalDateTime createdAt
    ) {
        this.id = id;
        this.senderId = senderId;
        this.senderName = senderName;
        this.recipientId = recipientId;
        this.recipientRole = recipientRole;
        this.message = message;
        this.createdAt = createdAt;
    }

    public NotificationDomain(Long senderId, String senderName, Long recipientId, UserRole recipientRole, String message, LocalDateTime createdAt) {
        this.id = null;
        this.senderId = senderId;
        this.senderName = senderName;
        this.recipientId = recipientId;
        this.recipientRole = recipientRole;
        this.message = message;
        this.createdAt = createdAt;
    }

    //Getters
    public Long getId() {
        return id;
    }

    public Long getSenderId() {
        return senderId;
    }

    public String getSenderName() {
        return senderName;
    }

    public Long getRecipientId() {
        return recipientId;
    }

    public UserRole getRecipientRole() {
        return recipientRole;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    //Setters
    public void setSenderId(Long senderId) {
        this.senderId = senderId;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public void setRecipientId(Long recipientId) {
        this.recipientId = recipientId;
    }

    public void setRecipientRole(UserRole recipientRole) {
        this.recipientRole = recipientRole;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
