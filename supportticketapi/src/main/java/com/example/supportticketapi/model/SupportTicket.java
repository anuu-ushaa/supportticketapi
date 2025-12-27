package com.example.supportticketapi.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.Instant;

@Data
@Entity
@Table(name = "support_tickets")
public class SupportTicket {

    @Id
    private String id;

    private Integer userId;
    private String subject;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String status;
    private String priority;
    private String category;
    private Integer assignedTo;

    @Column(columnDefinition = "TEXT")
    private String response;

    private Instant createdAt;
    private Instant updatedAt;
    private String attachmentUrl;
}
