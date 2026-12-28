package com.example.reviews;

public class ReviewNotFoundException extends RuntimeException {
    public ReviewNotFoundException(Long id) {
        super("Review " + id + " not found");
    }
}