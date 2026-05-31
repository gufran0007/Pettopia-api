package pettopia.api.com.service;

import org.springframework.stereotype.Service;
import pettopia.api.com.entities.Product;
import pettopia.api.com.repository.ProductRepository;
import pettopia.api.com.dto.ProductDiscoveryDTO;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductDiscoveryService {

    private final ProductRepository productRepository;

    public ProductDiscoveryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductDiscoveryDTO> discoverProducts(String sort) {

        List<Product> products = productRepository.findActiveProducts();

        List<ProductDiscoveryDTO> dtos = products.stream().map(p -> {

            double avgRating = p.getReviews().stream()
                    .mapToInt(r -> r.getRating())
                    .average()
                    .orElse(0);

            long reviewCount = p.getReviews().size();

            long unitsSoldLast30Days = p.getOrderItems().stream()
                    .filter(i -> i.getOrder().getOrderDate()
                            .isAfter(java.time.LocalDateTime.now().minusDays(30)))
                    .mapToLong(i -> Long.valueOf(i.getQuantity()))
                    .sum();

            double trendingScore =
                    (avgRating * 2)
                            + (unitsSoldLast30Days * 0.5)
                            + (reviewCount * 0.2);

            return new ProductDiscoveryDTO(
                    p.getProductId(),
                    p.getName(),
                    p.getPrice(),
                    avgRating,
                    reviewCount,
                    unitsSoldLast30Days,
                    trendingScore
            );

        }).collect(Collectors.toList());

        switch (sort.toLowerCase()) {

            case "trending":
                dtos.sort(Comparator.comparing(ProductDiscoveryDTO::getTrendingScore).reversed());
                break;

            case "top_rated":
                dtos.sort(Comparator.comparing(ProductDiscoveryDTO::getAverageRating).reversed());
                break;

            case "most_reviewed":
                dtos.sort(Comparator.comparing(ProductDiscoveryDTO::getReviewCount).reversed());
                break;

            case "price_asc":
                dtos.sort(Comparator.comparing(ProductDiscoveryDTO::getPrice));
                break;

            case "price_desc":
                dtos.sort(Comparator.comparing(ProductDiscoveryDTO::getPrice).reversed());
                break;

            default:
                dtos.sort(Comparator.comparing(ProductDiscoveryDTO::getTrendingScore).reversed());
        }

        return dtos;
    }
}

