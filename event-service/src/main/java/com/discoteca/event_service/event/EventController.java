package com.discoteca.event_service.event;

import com.discoteca.eventservice.dto.EventRequest;
import com.discoteca.eventservice.dto.EventResponse;
import com.discoteca.eventservice.service.EventService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/event")
@RequiredArgsConstructor
public class EventController {
    
    private final EventService eventService;
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(security = @SecurityRequirement(name = "bearer-key"))
    public EventResponse createEvent(@RequestBody EventRequest eventRequest) {
        return eventService.createEvent(eventRequest);
    }
    
    @GetMapping
    @Operation(security = @SecurityRequirement(name = "bearer-key"))
    public List<EventResponse> getAllEvents() {
        return eventService.getAllEvents();
    }
} {
    
}
