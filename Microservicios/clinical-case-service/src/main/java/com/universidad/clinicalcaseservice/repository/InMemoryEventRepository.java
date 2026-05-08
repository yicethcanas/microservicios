package com.universidad.clinicalcaseservice.repository;

import com.universidad.clinicalcaseservice.model.Event;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryEventRepository implements EventRepository {

    private final List<Event> events = new ArrayList<>();

    @Override
    public synchronized Event save(Event event) {
        events.add(event);
        return event;
    }

    @Override
    public synchronized List<Event> findAll() {
        return List.copyOf(events);
    }
}
