package com.mpt.hotel.rooms.controller;

import com.mpt.hotel.rooms.model.RoomModel;
import com.mpt.hotel.rooms.service.RoomService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class RoomController {
    private final RoomService service;

    public RoomController(RoomService service) { this.service = service; }

    @GetMapping("/rooms")
    public String getAll(Model model) {
        model.addAttribute("rooms", service.viewAll());
        model.addAttribute("roomTypes", getRoomTypes());
        return "rooms/rooms";
    }

    @PostMapping("/rooms/add")
    public String add(@RequestParam String number,
                      @RequestParam int floor,
                      @RequestParam String roomType,
                      @RequestParam(defaultValue = "true") boolean available) {
        RoomModel m = new RoomModel(0, number, floor, roomType, available);
        service.add(m);
        return "redirect:/rooms";
    }

    @PostMapping("/rooms/update")
    public String update(@RequestParam int roomId,
                         @RequestParam String number,
                         @RequestParam int floor,
                         @RequestParam String roomType,
                         @RequestParam(defaultValue = "true") boolean available) {
        RoomModel m = new RoomModel(roomId, number, floor, roomType, available);
        service.update(m);
        return "redirect:/rooms";
    }

    @PostMapping("/rooms/delete")
    public String delete(@RequestParam int roomId) {
        service.delete(roomId);
        return "redirect:/rooms";
    }

    @GetMapping("/rooms/findById")
    public String findById(@RequestParam int id, Model model) {
        model.addAttribute("room", service.findById(id));
        return "rooms/room-details";
    }

    @GetMapping("/rooms/search")
    public String searchByNumber(@RequestParam String number, Model model) {
        model.addAttribute("rooms", service.findByNumber(number));
        model.addAttribute("number", number);
        return "rooms/room-search-results";
    }

    @GetMapping("/rooms/paged")
    public String paged(@RequestParam(defaultValue = "1") int page,
                        @RequestParam(defaultValue = "10") int size,
                        Model model) {
        int idx = Math.max(0, page - 1);
        model.addAttribute("rooms", service.viewAll(idx, size));
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        model.addAttribute("roomTypes", getRoomTypes());
        return "rooms/rooms";
    }

    // Метод для получения списка типов номеров
    private List<String> getRoomTypes() {
        return List.of("Стандарт", "Бизнес", "Люкс", "Премиум", "Семейный", "Делюкс");
    }
}