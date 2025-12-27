package com.example.supportticketapi.service;

import com.example.supportticketapi.dto.SupportTicketDTO;
import com.example.supportticketapi.model.SupportTicket;
import com.example.supportticketapi.repository.SupportTicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SupportTicketServiceImpl implements SupportTicketService {

    private final SupportTicketRepository repository;

    @Override
    public SupportTicketDTO create(SupportTicketDTO dto) {
        SupportTicket ticket = toEntity(dto);
        return toDTO(repository.save(ticket));
    }

    @Override
    public List<SupportTicketDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public SupportTicketDTO getById(String id) {
        return repository.findById(id)
                .map(this::toDTO)
                .orElse(null);
    }

    private SupportTicket toEntity(SupportTicketDTO d) {
        SupportTicket t = new SupportTicket();
        t.setId(d.getId());
        t.setUserId(d.getUserId());
        t.setSubject(d.getSubject());
        t.setDescription(d.getDescription());
        t.setStatus(d.getStatus());
        t.setPriority(d.getPriority());
        t.setCategory(d.getCategory());
        t.setAssignedTo(d.getAssignedTo());
        t.setResponse(d.getResponse());
        t.setCreatedAt(d.getCreatedAt());
        t.setUpdatedAt(d.getUpdatedAt());
        t.setAttachmentUrl(d.getAttachmentUrl());
        return t;
    }

    private SupportTicketDTO toDTO(SupportTicket t) {
        SupportTicketDTO d = new SupportTicketDTO();
        d.setId(t.getId());
        d.setUserId(t.getUserId());
        d.setSubject(t.getSubject());
        d.setDescription(t.getDescription());
        d.setStatus(t.getStatus());
        d.setPriority(t.getPriority());
        d.setCategory(t.getCategory());
        d.setAssignedTo(t.getAssignedTo());
        d.setResponse(t.getResponse());
        d.setCreatedAt(t.getCreatedAt());
        d.setUpdatedAt(t.getUpdatedAt());
        d.setAttachmentUrl(t.getAttachmentUrl());
        return d;
    }
}
