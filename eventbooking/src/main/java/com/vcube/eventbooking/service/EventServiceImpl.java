package com.vcube.eventbooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.eventbooking.model.Event;
import com.vcube.eventbooking.repo.EventRepository;

@Service
public class EventServiceImpl implements EventService{

	@Autowired
	private EventRepository eventRepository;

	@Override
	public List<Event> getAllEvents() {

		return eventRepository.findAll();
	}

	@Override
	public Event getEventById(Long id) {

		return eventRepository.findById(id).orElseThrow();
	}

	@Override
	public Event saveEvent(Event event) {

		return eventRepository.save(event);
	}

	public void deleteEvent(Long id) {
		eventRepository.deleteById(id);

	}

}

