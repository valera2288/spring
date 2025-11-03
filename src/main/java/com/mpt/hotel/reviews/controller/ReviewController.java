package com.mpt.hotel.reviews.controller;

import com.mpt.hotel.reviews.model.ReviewModel;
import com.mpt.hotel.reviews.service.ReviewService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class ReviewController {
    private final ReviewService service;

    public ReviewController(ReviewService service) { this.service = service; }

    @GetMapping("/reviews")
    public String getAll(Model model) {
        model.addAttribute("reviews", service.viewAll());
        return "reviews/reviews";
    }

    @PostMapping("/reviews/add")
    public String add(@RequestParam int guestId,
                      @RequestParam int rating,
                      @RequestParam String comment) {
        ReviewModel m = new ReviewModel(0, guestId, rating, comment, LocalDateTime.now());
        service.add(m);
        return "redirect:/reviews";
    }

    @PostMapping("/reviews/update")
    public String update(@RequestParam int reviewId,
                         @RequestParam int guestId,
                         @RequestParam int rating,
                         @RequestParam String comment) {
        ReviewModel m = new ReviewModel(reviewId, guestId, rating, comment, LocalDateTime.now());
        service.update(m);
        return "redirect:/reviews";
    }

    @PostMapping("/reviews/delete")
    public String delete(@RequestParam int reviewId) {
        service.delete(reviewId);
        return "redirect:/reviews";
    }

    @GetMapping("/reviews/findById")
    public String findById(@RequestParam int id, Model model) {
        model.addAttribute("review", service.findById(id));
        return "reviews/review-details";
    }

    @GetMapping("/reviews/search")
    public String searchByGuest(@RequestParam int guestId, Model model) {
        List<ReviewModel> list = service.findByGuestId(guestId);
        model.addAttribute("reviews", list);
        model.addAttribute("guestId", guestId);
        return "reviews/review-search-results";
    }

    @GetMapping("/reviews/paged")
    public String paged(@RequestParam(defaultValue = "1") int page,
                        @RequestParam(defaultValue = "10") int size,
                        Model model) {
        int idx = Math.max(0, page - 1);
        model.addAttribute("reviews", service.viewAll(idx, size));
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        return "reviews/reviews";
    }
}
