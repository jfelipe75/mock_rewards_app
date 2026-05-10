package com.rewardsapp.catalog;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/catalog")
public class CatalogController {
    private CatalogService service;

    public CatalogController(CatalogService service) {
        this.service = service;
    }
@GetMapping("/all")
@ResponseStatus(HttpStatus.OK)
    public List<Catalog> getCatalog() {
        return service.getCatalog();
    }

}
