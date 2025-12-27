package com.example.supportticketapi.service;

import com.example.supportticketapi.dto.SupportTicketDTO;
import java.util.List;

public interface SupportTicketService {
    SupportTicketDTO create(SupportTicketDTO dto);
    List<SupportTicketDTO> getAll();
    SupportTicketDTO getById(String id);
}
