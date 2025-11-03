package com.mpt.hotel.payments.controller;

import com.mpt.hotel.payments.model.PaymentModel;
import com.mpt.hotel.payments.service.PaymentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class PaymentController {
    private final PaymentService service;

    public PaymentController(PaymentService service) { this.service = service; }

    @GetMapping("/payments")
    public String getAll(Model model) {
        model.addAttribute("payments", service.viewAll());
        return "payments/payments";
    }

    @PostMapping("/payments/add")
    public String add(@RequestParam int reservationId,
                      @RequestParam int paymentStatusId,
                      @RequestParam double amount,
                      @RequestParam int paymentMethodId,
                      @RequestParam String paymentDate) {
        LocalDate d = LocalDate.parse(paymentDate);
        PaymentModel m = new PaymentModel(0, reservationId, paymentStatusId, amount, paymentMethodId, d);
        service.add(m);
        return "redirect:/payments";
    }

    @PostMapping("/payments/update")
    public String update(@RequestParam int paymentId,
                         @RequestParam int reservationId,
                         @RequestParam int paymentStatusId,
                         @RequestParam double amount,
                         @RequestParam int paymentMethodId,
                         @RequestParam String paymentDate) {
        LocalDate d = LocalDate.parse(paymentDate);
        PaymentModel m = new PaymentModel(paymentId, reservationId, paymentStatusId, amount, paymentMethodId, d);
        service.update(m);
        return "redirect:/payments";
    }

    @PostMapping("/payments/delete")
    public String delete(@RequestParam int paymentId) {
        service.delete(paymentId);
        return "redirect:/payments";
    }

    @GetMapping("/payments/findById")
    public String findById(@RequestParam int id, Model model) {
        model.addAttribute("payment", service.findById(id));
        return "payments/payment-details";
    }

    @GetMapping("/payments/search")
    public String searchByReservation(@RequestParam int reservationId, Model model) {
        List<PaymentModel> list = service.findByReservationId(reservationId);
        model.addAttribute("payments", list);
        model.addAttribute("reservationId", reservationId);
        return "payments/payment-search-results";
    }

    @GetMapping("/payments/paged")
    public String paged(@RequestParam(defaultValue = "1") int page,
                        @RequestParam(defaultValue = "10") int size,
                        Model model) {
        int idx = Math.max(0, page - 1);
        model.addAttribute("payments", service.viewAll(idx, size));
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        return "payments/payments";
    }
}
