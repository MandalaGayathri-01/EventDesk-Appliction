package com.vcube.eventbooking.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vcube.eventbooking.model.Booking;

@Service
public interface BookingService {

	 Booking bookTickets(Long eventId, Long userId, int tickets);

	    List<Booking> getBookingsByUser(Long userId);

	    List<Booking> getBookingsByEvent(Long eventId);

	    List<Object[]> getBookingCountByEvent();

	    List<Object[]> getRevenueByEvent();

	    List<Object[]> getBookingsByUserReport();
}
