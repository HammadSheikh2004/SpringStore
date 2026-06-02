package com.mhis.springpractice.repository;

import com.mhis.springpractice.entities.Products;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Products, Integer> {

}
