package com.ashwani.ecommerce_api.config;

import com.ashwani.ecommerce_api.entity.Category;
import com.ashwani.ecommerce_api.entity.Product;
import com.ashwani.ecommerce_api.repository.CategoryRepository;
import com.ashwani.ecommerce_api.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class StorefrontSeed {
    @Bean
    CommandLineRunner seedStorefront(CategoryRepository categories, ProductRepository products) {
        return args -> {
            if (categories.count() > 0 || products.count() > 0) return;
            List<Category> groups = categories.saveAll(List.of(
                    new Category("Home & Living"),
                    new Category("Accessories"),
                    new Category("Lifestyle"),
                    new Category("Workspace")
            ));
            LocalDateTime now = LocalDateTime.now();
            products.saveAll(List.of(
                    new Product("Sculpted Ceramic Vase", "A softly sculpted statement piece for shelves and tables.", new BigDecimal("1299"), 24, "https://images.unsplash.com/photo-1578500494198-246f612d3b3d?auto=format&fit=crop&w=900&q=85", now, groups.get(0)),
                    new Product("Everyday Tote", "A roomy carry-all for all the things that matter.", new BigDecimal("899"), 35, "https://images.unsplash.com/photo-1548036328-c9fa89d128fa", now, groups.get(1)),
                    new Product("Linen Cushion Cover", "A tactile layer in a calm, natural finish.", new BigDecimal("749"), 40, "https://images.unsplash.com/photo-1584100936595-c0654b55a2e2?auto=format&fit=crop&w=900&q=85", now, groups.get(0)),
                    new Product("Minimal Desk Clock", "A quiet little reminder to make time for what matters.", new BigDecimal("1599"), 18, "https://images.unsplash.com/photo-1501139083538-0139583c060f", now, groups.get(3)),
                    new Product("Everyday Journal", "A considered space for notes, plans and passing thoughts.", new BigDecimal("499"), 60, "https://images.unsplash.com/photo-1517842645767-c639042777db", now, groups.get(2)),
                    new Product("Stoneware Coffee Cup", "An easy favourite for slow mornings.", new BigDecimal("599"), 28, "https://images.unsplash.com/photo-1514228742587-6b1558fcca3d?auto=format&fit=crop&w=900&q=85", now, groups.get(0))
            ));
        };
    }
}
