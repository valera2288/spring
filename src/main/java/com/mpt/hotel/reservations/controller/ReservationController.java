package com.mpt.hotel.reservations.controller;

import com.mpt.hotel.reservations.model.ReservationModel;
import com.mpt.hotel.reservations.service.ReservationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class ReservationController {
    private final ReservationService service;

    public ReservationController(ReservationService service) { this.service = service; }

    @GetMapping("/reservations")
    public String getAll(Model model) {
        model.addAttribute("reservations", service.viewAll());
        return "reservations/reservations";
    }

    @PostMapping("/reservations/add")
    public String add(@RequestParam int guestId,
                      @RequestParam int roomId,
                      @RequestParam String fromDate,
                      @RequestParam String toDate,
                      @RequestParam(defaultValue = "BOOKED") String status) {
        LocalDate f = LocalDate.parse(fromDate);
        LocalDate t = LocalDate.parse(toDate);
        ReservationModel m = new ReservationModel(0, guestId, roomId, f, t, status);
        service.add(m);
        return "redirect:/reservations";
    }

    @PostMapping("/reservations/update")
    public String update(@RequestParam int reservationId,
                         @RequestParam int guestId,
                         @RequestParam int roomId,
                         @RequestParam String fromDate,
                         @RequestParam String toDate,
                         @RequestParam String status) {
        LocalDate f = LocalDate.parse(fromDate);
        LocalDate t = LocalDate.parse(toDate);
        ReservationModel m = new ReservationModel(reservationId, guestId, roomId, f, t, status);
        service.update(m);
        return "redirect:/reservations";
    }

    @PostMapping("/reservations/delete")
    public String delete(@RequestParam int reservationId) {
        service.delete(reservationId);
        return "redirect:/reservations";
    }

    @GetMapping("/reservations/findById")
    public String findById(@RequestParam int id, Model model) {
        model.addAttribute("reservation", service.findById(id));
        return "reservations/reservation-details";
    }

    @GetMapping("/reservations/search")
    public String searchByGuest(@RequestParam int guestId, Model model) {
        List<ReservationModel> list = service.findByGuestId(guestId);
        model.addAttribute("reservations", list);
        model.addAttribute("guestId", guestId);
        return "reservations/reservation-search-results";
    }

    @GetMapping("/reservations/paged")
    public String paged(@RequestParam(defaultValue = "1") int page,
                        @RequestParam(defaultValue = "10") int size,
                        Model model) {
        int idx = Math.max(0, page - 1);
        model.addAttribute("reservations", service.viewAll(idx, size));
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        return "reservations/reservations";
    }
}
