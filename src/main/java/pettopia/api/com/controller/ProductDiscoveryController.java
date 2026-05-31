package pettopia.api.com.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pettopia.api.com.service.ProductDiscoveryService;

@RestController
@RequestMapping("/products")
public class ProductDiscoveryController {

    private final ProductDiscoveryService service;

    public ProductDiscoveryController(ProductDiscoveryService service) {
        this.service = service;
    }

    @GetMapping("/discovery")
    public ResponseEntity<?> discoverProducts(
            @RequestParam(defaultValue = "trending") String sort) {

        return ResponseEntity.ok(service.discoverProducts(sort));
    }
}
