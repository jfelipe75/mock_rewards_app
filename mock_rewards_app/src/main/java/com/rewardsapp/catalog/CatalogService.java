package com.rewardsapp.catalog;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogService {
    private CatalogRepository repo;

    public CatalogService(CatalogRepository repo) {
        this.repo = repo;
    }
    public List<Catalog> getCatalog() {
        return repo.findAll();
    }
}
