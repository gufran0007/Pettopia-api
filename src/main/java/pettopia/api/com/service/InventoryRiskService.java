package pettopia.api.com.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pettopia.api.com.dto.InventoryRiskDTO;
import pettopia.api.com.entities.Product;
import pettopia.api.com.repository.InventoryRiskRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Service
public class InventoryRiskService {

    private static final Set<String> VALID_RISKS = Set.of("high", "medium", "low");
    private final InventoryRiskRepository repo;

    public InventoryRiskService(InventoryRiskRepository repo) {
        this.repo = repo;
    }

    public List<InventoryRiskDTO> getRisks(String riskParam) {

        if (riskParam != null && !VALID_RISKS.contains(riskParam.toLowerCase()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid risk. Use: high, medium, low");

        return repo.findActiveProductsWithRecentSales(LocalDateTime.now().minusDays(7))
                .stream()
                .map(row -> {
                    Product p = (Product) row[0];
                    long sold = ((Number) row[1]).longValue();
                    int stock = p.getStockQuantity() != null ? p.getStockQuantity() : 0;
                    boolean noSales = sold == 0;
                    double avgDaily = sold / 7.0;
                    double cover = noSales ? 999 : stock / avgDaily;

                    String risk = (stock == 0 || (!noSales && cover < 7)) ? "high"
                            : (!noSales && cover <= 14) ? "medium"
                            : "low";

                    return new InventoryRiskDTO(p.getProductId(), p.getName(), p.getPrice(),
                            stock, sold,
                            Math.round(avgDaily * 100.0) / 100.0,
                            noSales ? null : Math.round(cover * 100.0) / 100.0,
                            risk, noSales);
                })
                .filter(dto -> riskParam == null || dto.riskLevel().equals(riskParam.toLowerCase()))
                .sorted((a, b) -> riskOrder(a.riskLevel()) - riskOrder(b.riskLevel()))
                .toList();
    }

    private int riskOrder(String r) {
        return switch (r) { case "high" -> 0; case "medium" -> 1; default -> 2; };
    }
}