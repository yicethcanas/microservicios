package com.universidad.clinicalcaseservice.controller;

import com.universidad.clinicalcaseservice.model.Event;
import com.universidad.clinicalcaseservice.service.EventService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/events")
    public List<Event> findAll() {
        return eventService.findAll();
    }
}
