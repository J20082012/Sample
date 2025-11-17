package com.swaphub.service;

import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class EbayService {
    private final Random random = new Random();
    // Mock valuation: returns random price between 20 and 800
    public double estimatePrice(String keyword) {
        return 20 + (780 * random.nextDouble());
    }
}
