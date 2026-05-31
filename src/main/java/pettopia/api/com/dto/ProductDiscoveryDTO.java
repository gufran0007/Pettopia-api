package pettopia.api.com.dto;

import java.math.BigDecimal;

public class ProductDiscoveryDTO {

    private Integer productId;
    private String name;
    private BigDecimal price;

    private Double averageRating;
    private Long reviewCount;
    private Long unitsSoldLast30Days;

    private Double trendingScore;

    public ProductDiscoveryDTO(Integer productId,
                               String name,
                               BigDecimal price,
                               Double averageRating,
                               Long reviewCount,
                               Long unitsSoldLast30Days,
                               Double trendingScore) {

        this.productId = productId;
        this.name = name;
        this.price = price;
        this.averageRating = averageRating;
        this.reviewCount = reviewCount;
        this.unitsSoldLast30Days = unitsSoldLast30Days;
        this.trendingScore = trendingScore;
    }

    // ===== GETTERS =====

    public Integer getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Double getAverageRating() {
        return averageRating;
    }

    public Long getReviewCount() {
        return reviewCount;
    }

    public Long getUnitsSoldLast30Days() {
        return unitsSoldLast30Days;
    }

    public Double getTrendingScore() {
        return trendingScore;
    }
}
