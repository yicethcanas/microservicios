package com.universidad.clinicalcaseservice.service;

import com.universidad.clinicalcaseservice.model.Event;
import com.universidad.clinicalcaseservice.repository.EventRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> findAll() {
        return eventRepository.findAll();
    }
}
