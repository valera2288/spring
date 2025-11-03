package com.mpt.hotel.room_types.controller;

import com.mpt.hotel.room_types.model.RoomTypeModel;
import com.mpt.hotel.room_types.service.RoomTypeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RoomTypeController {
    private final RoomTypeService service;

    public RoomTypeController(RoomTypeService service) { this.service = service; }

    @GetMapping("/room_types")
    public String getAll(Model model) {
        model.addAttribute("roomTypes", service.viewAll());
        return "room_types/room_types";
    }

    @PostMapping("/room_types/add")
    public String add(@RequestParam String name,
                      @RequestParam String description,
                      @RequestParam double pricePerNight) {
        RoomTypeModel m = new RoomTypeModel(0, name, description, pricePerNight);
        service.add(m);
        return "redirect:/room_types";
    }

    @PostMapping("/room_types/update")
    public String update(@RequestParam int roomTypeId,
                         @RequestParam String name,
                         @RequestParam String description,
                         @RequestParam double pricePerNight) {
        RoomTypeModel m = new RoomTypeModel(roomTypeId, name, description, pricePerNight);
        service.update(m);
        return "redirect:/room_types";
    }

    @PostMapping("/room_types/delete")
    public String delete(@RequestParam int roomTypeId) {
        service.delete(roomTypeId);
        return "redirect:/room_types";
    }

    @GetMapping("/room_types/findById")
    public String findById(@RequestParam int id, Model model) {
        model.addAttribute("roomType", service.findById(id));
        return "room_types/room-type-details";
    }

    @GetMapping("/room_types/search")
    public String searchByName(@RequestParam String name, Model model) {
        model.addAttribute("roomTypes", service.findByName(name));
        model.addAttribute("name", name);
        return "room_types/room-type-search-results";
    }

    @GetMapping("/room_types/paged")
    public String paged(@RequestParam(defaultValue = "1") int page,
                        @RequestParam(defaultValue = "10") int size,
                        Model model) {
        int idx = Math.max(0, page - 1);
        model.addAttribute("roomTypes", service.viewAll(idx, size));
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        return "room_types/room_types";
    }
}
