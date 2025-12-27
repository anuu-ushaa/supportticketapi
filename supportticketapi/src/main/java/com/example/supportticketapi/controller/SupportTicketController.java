package com.example.supportticketapi.controller;

import com.example.supportticketapi.dto.SupportTicketDTO;
import com.example.supportticketapi.service.SupportTicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/support-tickets")
@RequiredArgsConstructor
public class SupportTicketController {

    private final SupportTicketService service;

    @PostMapping
    public SupportTicketDTO create(@RequestBody SupportTicketDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<SupportTicketDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public SupportTicketDTO getById(@PathVariable String id) {
        return service.getById(id);
    }
}
