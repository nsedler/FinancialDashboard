package com.nsedler.finance.dashboard.controller;

import com.nsedler.finance.dashboard.dto.CategoriesDto;
import com.nsedler.finance.dashboard.entity.Categories;
import com.nsedler.finance.dashboard.repository.CategoriesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/categories")
public class CategoriesController {

    private final CategoriesRepository categoriesRepository;

    @Autowired
    public CategoriesController(CategoriesRepository categoriesRepository) {
        this.categoriesRepository = categoriesRepository;
    }

    @GetMapping
    public List<CategoriesDto> getAllCategories() {
        return this.categoriesRepository.findAll()
                .stream()
                .map(c -> new CategoriesDto(c.getCategoryId(), c.getCategoryName()))
                .collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<CategoriesDto> save(@RequestBody CategoriesDto categoriesDto) {
        Categories categories = new Categories();
        categories.setCategoryName(categoriesDto.getCategoriesName());

        Categories saved = this.categoriesRepository.save(categories);
        CategoriesDto responseDto = new CategoriesDto(saved.getCategoryId(), saved.getCategoryName());

        return ResponseEntity.ok(responseDto);
    }


}
