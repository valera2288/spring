package com.mpt.hotel.reviews.repository;

import com.mpt.hotel.reviews.model.ReviewModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class InMemoryReviewRepository {
    private final List<ReviewModel> items = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public ReviewModel add(ReviewModel m) {
        m.setReviewId(idCounter.getAndIncrement());
        items.add(m);
        return m;
    }

    public ReviewModel update(ReviewModel m) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getReviewId() == m.getReviewId()) {
                items.set(i, m);
                return m;
            }
        }
        return null;
    }

    public void delete(int id) { items.removeIf(r -> r.getReviewId() == id); }

    public List<ReviewModel> findAll() { return new ArrayList<>(items); }

    public ReviewModel findById(int id) {
        return items.stream().filter(r -> r.getReviewId() == id).findFirst().orElse(null);
    }

    public List<ReviewModel> findByGuestId(int guestId) {
        List<ReviewModel> res = new ArrayList<>();
        for (ReviewModel r : items) if (r.getGuestId() == guestId) res.add(r);
        return res;
    }

    public List<ReviewModel> findPaged(int page, int size) {
        if (page < 0 || size <= 0) return List.of();
        int start = page * size; int end = Math.min(start + size, items.size());
        if (start >= items.size()) return List.of();
        return items.subList(start, end);
    }
}
