package com.swaphub.service;

import com.swaphub.model.Review;
import com.swaphub.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;
    public List<Review> findAll() { return reviewRepository.findAll(); }
    public void deleteById(Long id) { reviewRepository.deleteById(id); }
    public Review save(Review r) { return reviewRepository.save(r); }
}
