package com.example.supportticketapi.repository;

import com.example.supportticketapi.model.SupportTicket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupportTicketRepository extends JpaRepository<SupportTicket, String> {
}
