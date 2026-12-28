package com.example.reviews;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReviewService {

    private final ReviewRepository repository;

    public ReviewService(ReviewRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ReviewResponse create(ReviewRequest request) {
        Review review = new Review(request.responseId(), request.score(), request.feedback());
        return ReviewResponse.from(repository.save(review));
    }

    @Transactional(readOnly = true)
    public ReviewResponse get(Long id) {
        return repository.findById(id)
                .map(ReviewResponse::from)
                .orElseThrow(() -> new ReviewNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public List<ReviewResponse> list() {
        return repository.findAll().stream().map(ReviewResponse::from).toList();
    }
}