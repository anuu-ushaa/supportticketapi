package com.example.supportticketapi.dto;

import lombok.Data;
import java.time.Instant;

@Data
public class SupportTicketDTO {

    private String id;
    private Integer userId;
    private String subject;
    private String description;
    private String status;
    private String priority;
    private String category;
    private Integer assignedTo;
    private String response;
    private Instant createdAt;
    private Instant updatedAt;
    private String attachmentUrl;
}
