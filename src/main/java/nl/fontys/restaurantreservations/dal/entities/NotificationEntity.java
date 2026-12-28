package nl.fontys.restaurantreservations.dal.entities;

import jakarta.persistence.*;

import nl.fontys.restaurantreservations.bll.enums.UserRole;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class NotificationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sender_id")
    private Long senderId;

    @Column(name = "recipient_id")
    private Long recipientId;

    @Enumerated(EnumType.STRING)
    @Column(name = "recipient_role")
    private UserRole recipientRole;

    @Column(name = "message", nullable = false)
    private String message;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    public NotificationEntity() {
    }

    public NotificationEntity(Long id, Long senderId, Long recipientId, UserRole recipientRole, String message, LocalDateTime createdAt) {
        this.id = id;
        this.senderId = senderId;
        this.recipientId = recipientId;
        this.recipientRole = recipientRole;
        this.message = message;
        this.createdAt = createdAt;
    }

    public NotificationEntity(Long senderId, Long recipientId, UserRole recipientRole, String message, LocalDateTime createdAt) {
        this.id = null;
        this.senderId = senderId;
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