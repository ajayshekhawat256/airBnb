package com.codingshuttle.projects.airBnbApp.service;

import com.codingshuttle.projects.airBnbApp.dto.BookingDto;
import com.codingshuttle.projects.airBnbApp.dto.BookingRequest;
import com.codingshuttle.projects.airBnbApp.dto.GuestDto;
import com.codingshuttle.projects.airBnbApp.dto.HotelReportDto;
import com.codingshuttle.projects.airBnbApp.entity.Hotel;

import java.nio.file.AccessDeniedException;
import java.time.LocalDate;
import java.util.List;

public interface BookingService {
    BookingDto initialiseBooking(BookingRequest bookingRequest);

    BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList);

    List<BookingDto> findAllBookingByHotelId(Long hotel) throws AccessDeniedException;

    HotelReportDto getHotelReport(Long hotelId, LocalDate startDate,LocalDate endDate) throws AccessDeniedException;

}
