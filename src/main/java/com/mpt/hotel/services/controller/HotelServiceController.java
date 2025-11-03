package com.mpt.hotel.services.controller;

import com.mpt.hotel.services.model.HotelServiceModel;
import com.mpt.hotel.services.service.HotelServiceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class HotelServiceController {
    private final HotelServiceService service;

    public HotelServiceController(HotelServiceService service) { this.service = service; }

    @GetMapping("/services")
    public String getAll(Model model) {
        model.addAttribute("services", service.viewAll());
        return "services/services";
    }

    @PostMapping("/services/add")
    public String add(@RequestParam String name,
                      @RequestParam double price,
                      @RequestParam String description) {
        HotelServiceModel m = new HotelServiceModel(0, name, price, description);
        service.add(m);
        return "redirect:/services";
    }

    @PostMapping("/services/update")
    public String update(@RequestParam int serviceId,
                         @RequestParam String name,
                         @RequestParam double price,
                         @RequestParam String description) {
        HotelServiceModel m = new HotelServiceModel(serviceId, name, price, description);
        service.update(m);
        return "redirect:/services";
    }

    @PostMapping("/services/delete")
    public String delete(@RequestParam int serviceId) {
        service.delete(serviceId);
        return "redirect:/services";
    }

    @GetMapping("/services/findById")
    public String findById(@RequestParam int id, Model model) {
        model.addAttribute("service", service.findById(id));
        return "services/service-details";
    }

    @GetMapping("/services/search")
    public String search(@RequestParam String name, Model model) {
        model.addAttribute("services", service.findByName(name));
        model.addAttribute("name", name);
        return "services/service-search-results";
    }

    @GetMapping("/services/paged")
    public String paged(@RequestParam(defaultValue = "1") int page,
                        @RequestParam(defaultValue = "10") int size,
                        Model model) {
        int idx = Math.max(0, page - 1);
        model.addAttribute("services", service.viewAll(idx, size));
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        return "services/services";
    }
}
