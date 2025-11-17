package com.swaphub.controller;

import com.swaphub.model.Product;
import com.swaphub.model.Review;
import com.swaphub.model.User;
import com.swaphub.repository.ProductRepository;
import com.swaphub.service.ReviewService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class ReviewController {
    private final ReviewService reviewService;
    private final ProductRepository productRepository;

    @PostMapping("/reviews")
    public String addReview(@RequestParam Long productId,
                            @RequestParam String content,
                            @RequestParam Integer rating,
                            HttpSession session) {
        Object u = session.getAttribute("user");
        if (u == null) return "redirect:/login";
        User user = (User) u;
        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) return "redirect:/products";
        Review r = new Review();
        r.setUser(user);
        r.setProduct(product);
        r.setContent(content);
        r.setRating(rating);
        reviewService.save(r);
        return "redirect:/products";
    }

    @GetMapping("/reviews")
    public String listReviews(Model model) {
        model.addAttribute("reviews", reviewService.findAll());
        return "review";
    }
}
