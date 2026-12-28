package com.example.reviews;

import jakarta.persistence.*;

@Entity
@Table(name = "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String responseId;

    @Column(nullable = false)
    private int score;

    @Column(nullable = false, length = 1000)
    private String feedback;

    protected Review() {}

    public Review(String responseId, int score, String feedback) {
        this.responseId = responseId;
        this.score = score;
        this.feedback = feedback;
    }

    public Long getId() { return id; }
    public String getResponseId() { return responseId; }
    public int getScore() { return score; }
    public String getFeedback() { return feedback; }
}