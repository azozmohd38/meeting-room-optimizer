package com.codeline.meetingroomoptimizer.controller;

import com.codeline.meetingroomoptimizer.dto.BookingRequest;
import com.codeline.meetingroomoptimizer.dto.BookingResult;
import com.codeline.meetingroomoptimizer.service.BookingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/bookings/new")
    public String bookingForm(Model model) {
        if (!model.containsAttribute("bookingRequest")) {
            BookingRequest request = new BookingRequest();
            request.setBookingDate(LocalDate.now());
            model.addAttribute("bookingRequest", request);
        }
        return "booking-form";
    }

    @PostMapping("/bookings")
    public String createBooking(@ModelAttribute BookingRequest bookingRequest, RedirectAttributes redirectAttributes) {
        BookingResult result = bookingService.createBestFitBooking(bookingRequest);
        if (result.isSuccess()) {
            redirectAttributes.addFlashAttribute("success", result.getMessage());
            return "redirect:/bookings";
        }
        redirectAttributes.addFlashAttribute("error", result.getMessage());
        redirectAttributes.addFlashAttribute("bookingRequest", bookingRequest);
        return "redirect:/bookings/new";
    }

    @GetMapping("/bookings")
    public String bookings(Model model) {
        model.addAttribute("bookings", bookingService.getAllBookings());
        return "bookings";
    }

    @PostMapping("/bookings/{id}/cancel")
    public String cancelBooking(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        bookingService.cancelBooking(id);
        redirectAttributes.addFlashAttribute("success", "Booking cancelled successfully.");
        return "redirect:/bookings";
    }
}
