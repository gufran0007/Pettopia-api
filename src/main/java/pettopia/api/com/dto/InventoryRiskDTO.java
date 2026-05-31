package pettopia.api.com.dto;

import java.math.BigDecimal;

public record InventoryRiskDTO(
        Integer productId,
        String name,
        BigDecimal price,
        Integer stockQuantity,
        Long unitsSoldLast7Days,
        Double avgDailySales,
        Double daysOfCover,
        String riskLevel,
        Boolean noRecentSales
) {}