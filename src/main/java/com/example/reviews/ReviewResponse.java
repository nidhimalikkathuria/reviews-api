package com.example.reviews;

public record ReviewResponse(Long id, String responseId, int score, String feedback) {

    static ReviewResponse from(Review review) {
        return new ReviewResponse(
                review.getId(),
                review.getResponseId(),
                review.getScore(),
                review.getFeedback());
    }
}