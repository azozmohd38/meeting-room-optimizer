package com.codeline.meetingroomoptimizer.controller;

import com.codeline.meetingroomoptimizer.service.BookingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    private final BookingService bookingService;

    public DashboardController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("todayBookings", bookingService.getTodayBookings());
        model.addAttribute("utilizations", bookingService.getTodayUtilization());
        return "dashboard";
    }
}
