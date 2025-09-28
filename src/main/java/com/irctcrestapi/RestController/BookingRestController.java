package com.irctcrestapi.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.irctcrestapi.request.Passenger;
import com.irctcrestapi.response.Ticket;
import com.irctcrestapi.service.BookingService;

@RestController
@RequestMapping("/ticket")
public class BookingRestController {
	
	@Autowired
	private BookingService bookingservice;
	
	
	@PostMapping(consumes = "application/json", produces = "application/json")
	public ResponseEntity<Ticket> ticketBooking(@RequestBody Passenger passenger){
		Ticket ticket = bookingservice.bookTicket(passenger);
		return new ResponseEntity<>(ticket,HttpStatus.CREATED);
	}
	
	
	@GetMapping(value = "/{ticketNum}",produces = "application/json")
	public Ticket getTicketbyNum(@PathVariable Integer ticketNum) {
		return bookingservice.getTicket(ticketNum);
		
	}

}
