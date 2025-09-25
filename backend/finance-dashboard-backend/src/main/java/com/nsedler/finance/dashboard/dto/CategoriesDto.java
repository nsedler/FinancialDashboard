package com.nsedler.finance.dashboard.dto;

public class CategoriesDto {
    private Long categoriesId;
    private String categoriesName;

    public CategoriesDto(Long categoriesId, String categoriesName) {
        this.categoriesId = categoriesId;
        this.categoriesName = categoriesName;
    }

    public String getCategoriesName() {
        return this.categoriesName;
    }

    public String setCategoriesName(String categoriesName) {
        this.categoriesName = categoriesName;
        return this.categoriesName;
    }
}
