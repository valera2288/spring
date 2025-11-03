package com.mpt.hotel.guests.controller;

import com.mpt.hotel.guests.model.GuestModel;
import com.mpt.hotel.guests.service.GuestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class GuestController {

    @Autowired
    private GuestService guestService;

    @GetMapping("/guests")
    public String getAllGuests(Model model) {
        model.addAttribute("guests", guestService.viewAllGuests());
        return "guests/guests";
    }

    @PostMapping("/guests/add")
    public String addGuest(@RequestParam String firstName,
                           @RequestParam String lastName,
                           @RequestParam String email,
                           @RequestParam String phone) {
        GuestModel guest = new GuestModel(0, firstName, lastName, email, phone);
        guestService.addGuest(guest);
        return "redirect:/guests";
    }

    @PostMapping("/guests/update")
    public String updateGuest(@RequestParam int guestId,
                              @RequestParam String firstName,
                              @RequestParam String lastName,
                              @RequestParam String email,
                              @RequestParam String phone) {
        GuestModel guest = new GuestModel(guestId, firstName, lastName, email, phone);
        guestService.updateGuest(guest);
        return "redirect:/guests";
    }

    @PostMapping("/guests/delete")
    public String deleteGuest(@RequestParam int guestId) {
        guestService.deleteGuest(guestId);
        return "redirect:/guests";
    }

    @GetMapping("/guests/findById")
    public String findGuestById(@RequestParam int id, Model model) {
        model.addAttribute("guest", guestService.findGuestById(id));
        return "guests/guest-details";
    }

    @GetMapping("/guests/search")
    public String searchGuestsByLastName(@RequestParam String lastName, Model model) {
        List<GuestModel> guests = guestService.findGuestsByLastName(lastName);
        model.addAttribute("guests", guests);
        model.addAttribute("lastName", lastName);
        return "guests/guest-search-results";
    }

    @GetMapping("/guests/paged")
    public String viewAllGuestsPaged(@RequestParam(defaultValue = "1") int page,
                                     @RequestParam(defaultValue = "10") int size,
                                     Model model) {
        int pageIndex = page - 1;
        List<GuestModel> guests = guestService.viewAllGuests(pageIndex, size);
        model.addAttribute("guests", guests);
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        return "guests/guests";
    }
}
