package com.nsedler.finance.dashboard.repository;

import com.nsedler.finance.dashboard.entity.Categories;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriesRepository extends JpaRepository<Categories, Long> {
}
