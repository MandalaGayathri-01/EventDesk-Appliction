package com.vcube.eventbooking.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vcube.eventbooking.model.Event;

@Service
public interface EventService {
	
	List<Event> getAllEvents();

	Event getEventById(Long id);

	Event saveEvent(Event event);

	void deleteEvent(Long id);

}
