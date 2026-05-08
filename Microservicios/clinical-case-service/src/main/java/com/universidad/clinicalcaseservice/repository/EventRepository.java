package com.universidad.clinicalcaseservice.repository;

import com.universidad.clinicalcaseservice.model.Event;
import java.util.List;

public interface EventRepository {

    Event save(Event event);

    List<Event> findAll();
}
