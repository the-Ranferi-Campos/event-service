package com.discoteca.event_service.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EventResponse {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime dateTime;
    private String location;
    private String djName;
    private String specialFeatures;
    private Double price;
    private Integer capacity;
    private String imageUrl;
}