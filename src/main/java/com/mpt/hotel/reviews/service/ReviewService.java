package com.mpt.hotel.reviews.service;

import com.mpt.hotel.reviews.model.ReviewModel;

import java.util.List;

public interface ReviewService {
    List<ReviewModel> viewAll();
    ReviewModel add(ReviewModel m);
    ReviewModel update(ReviewModel m);
    void delete(int id);
    ReviewModel findById(int id);
    List<ReviewModel> findByGuestId(int guestId);
    List<ReviewModel> viewAll(int page, int size);
}
