package com.onlineshopping.product.dto;

import com.onlineshopping.product.entity.Category;
import com.onlineshopping.product.entity.Review;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class ProductResponse {
    private Long id;
    private String name;
    private BigDecimal price;
    private String description;
    private Category category;
    private String subCategory;
    private String brand;
    private String imageUrl;
    private Integer stockQuantity;
    private List<Review> reviews; // For simplicity, we keep using Review entity, could be ReviewDTO later
}
