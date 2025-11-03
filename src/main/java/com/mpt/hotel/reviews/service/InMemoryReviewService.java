package com.mpt.hotel.reviews.service;

import com.mpt.hotel.reviews.model.ReviewModel;
import com.mpt.hotel.reviews.repository.InMemoryReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InMemoryReviewService implements ReviewService {
    private final InMemoryReviewRepository repo;

    public InMemoryReviewService(InMemoryReviewRepository repo) { this.repo = repo; }

    @Override public List<ReviewModel> viewAll() { return repo.findAll(); }
    @Override public ReviewModel add(ReviewModel m) { return repo.add(m); }
    @Override public ReviewModel update(ReviewModel m) { return repo.update(m); }
    @Override public void delete(int id) { repo.delete(id); }
    @Override public ReviewModel findById(int id) { return repo.findById(id); }
    @Override public List<ReviewModel> findByGuestId(int guestId) { return repo.findByGuestId(guestId); }
    @Override public List<ReviewModel> viewAll(int page, int size) { return repo.findPaged(page, size); }
}
