package com.discoteca.event_service.service;

import com.discoteca.eventservice.dto.EventRequest;
import com.discoteca.eventservice.dto.EventResponse;
import com.discoteca.eventservice.model.Event;
import com.discoteca.eventservice.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Services
@RequiredArgsConstructor
public class EventService {
    
    private final EventRepository eventRepository;
    
    public EventResponse createEvent(EventRequest eventRequest) {
        Event event = mapToEvent(eventRequest);
        event = eventRepository.save(event);
        return mapToEventResponse(event);
    }
    
    public List<EventResponse> getAllEvents() {
        return eventRepository.findAll().stream()
                .map(this::mapToEventResponse)
                .collect(Collectors.toList());
    }
    
    // Otros métodos según necesidad
    
    private Event mapToEvent(EventRequest eventRequest) {
        Event event = new Event();
        event.setTitle(eventRequest.getTitle());
        event.setDescription(eventRequest.getDescription());
        event.setDateTime(eventRequest.getDateTime());
        event.setLocation(eventRequest.getLocation());
        event.setDjName(eventRequest.getDjName());
        event.setSpecialFeatures(eventRequest.getSpecialFeatures());
        event.setPrice(eventRequest.getPrice());
        event.setCapacity(eventRequest.getCapacity());
        event.setImageUrl(eventRequest.getImageUrl());
        return event;
    }
    
    private EventResponse mapToEventResponse(Event event) {
        EventResponse response = new EventResponse();
        response.setId(event.getId());
        response.setTitle(event.getTitle());
        response.setDescription(event.getDescription());
        response.setDateTime(event.getDateTime());
        response.setLocation(event.getLocation());
        response.setDjName(event.getDjName());
        response.setSpecialFeatures(event.getSpecialFeatures());
        response.setPrice(event.getPrice());
        response.setCapacity(event.getCapacity());
        response.setImageUrl(event.getImageUrl());
        return response;
    }
}