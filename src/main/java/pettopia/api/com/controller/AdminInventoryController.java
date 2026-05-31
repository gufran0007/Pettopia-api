package pettopia.api.com.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import pettopia.api.com.service.InventoryRiskService;

@RestController
@RequestMapping("/admin/inventory")
public class AdminInventoryController {

    private final InventoryRiskService service;

    public AdminInventoryController(InventoryRiskService service) {
        this.service = service;
    }

    @GetMapping("/risks")
    @PreAuthorize("hasAnyRole('admin', 'manager')")
    public Object getRisks(@RequestParam(required = false) String risk) {
        return service.getRisks(risk);
    }
}