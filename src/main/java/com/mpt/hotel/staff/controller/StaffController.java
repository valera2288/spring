package com.mpt.hotel.staff.controller;

import com.mpt.hotel.staff.model.StaffModel;
import com.mpt.hotel.staff.service.StaffService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class StaffController {
    private final StaffService service;

    public StaffController(StaffService service) { this.service = service; }

    @GetMapping("/staff")
    public String getAll(Model model) {
        model.addAttribute("staff", service.viewAll());
        return "staff/staff";
    }

    @PostMapping("/staff/add")
    public String add(@RequestParam String firstName,
                      @RequestParam String lastName,
                      @RequestParam String role,
                      @RequestParam String email) {
        StaffModel s = new StaffModel(0, firstName, lastName, role, email);
        service.add(s);
        return "redirect:/staff";
    }

    @PostMapping("/staff/update")
    public String update(@RequestParam int staffId,
                         @RequestParam String firstName,
                         @RequestParam String lastName,
                         @RequestParam String role,
                         @RequestParam String email) {
        StaffModel s = new StaffModel(staffId, firstName, lastName, role, email);
        service.update(s);
        return "redirect:/staff";
    }

    @PostMapping("/staff/delete")
    public String delete(@RequestParam int staffId) {
        service.delete(staffId);
        return "redirect:/staff";
    }

    @GetMapping("/staff/findById")
    public String findById(@RequestParam int id, Model model) {
        model.addAttribute("staffMember", service.findById(id));
        return "staff/staff-details";
    }

    @GetMapping("/staff/search")
    public String searchByRole(@RequestParam String role, Model model) {
        List<StaffModel> list = service.findByRole(role);
        model.addAttribute("staff", list);
        model.addAttribute("role", role);
        return "staff/staff-search-results";
    }

    @GetMapping("/staff/paged")
    public String paged(@RequestParam(defaultValue = "1") int page,
                        @RequestParam(defaultValue = "10") int size,
                        Model model) {
        int idx = Math.max(0, page - 1);
        model.addAttribute("staff", service.viewAll(idx, size));
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        return "staff/staff";
    }
}
