package com.mpt.hotel.reviews.model;

import java.time.LocalDateTime;

public class ReviewModel {
    private int reviewId;
    private int guestId;
    private int rating;
    private String comment;
    private LocalDateTime createdAt;

    public ReviewModel() { this.createdAt = LocalDateTime.now(); }

    public ReviewModel(int reviewId, int guestId, int rating, String comment, LocalDateTime createdAt) {
        this.reviewId = reviewId;
        this.guestId = guestId;
        this.rating = rating;
        this.comment = comment;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
    }

    public int getReviewId() { return reviewId; }
    public void setReviewId(int reviewId) { this.reviewId = reviewId; }

    public int getGuestId() { return guestId; }
    public void setGuestId(int guestId) { this.guestId = guestId; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
