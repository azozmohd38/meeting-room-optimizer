package com.codeline.meetingroomoptimizer.controller;

import com.codeline.meetingroomoptimizer.model.Room;
import com.codeline.meetingroomoptimizer.service.RoomService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class RoomController {
    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping("/rooms")
    public String rooms(Model model) {
        if (!model.containsAttribute("room")) {
            model.addAttribute("room", new Room());
        }
        model.addAttribute("rooms", roomService.getAllRooms());
        return "rooms";
    }

    @PostMapping("/rooms")
    public String addRoom(@ModelAttribute Room room, RedirectAttributes redirectAttributes) {
        try {
            roomService.saveRoom(room);
            redirectAttributes.addFlashAttribute("success", "Room added successfully.");
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/rooms";
    }

    @PostMapping("/rooms/{id}/delete")
    public String deleteRoom(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            roomService.deleteRoom(id);
            redirectAttributes.addFlashAttribute("success", "Room deleted successfully.");
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("error", "This room cannot be deleted while it has bookings.");
        }
        return "redirect:/rooms";
    }
}
