package com.niranjan.Ecom_Proj.repo;

import com.niranjan.Ecom_Proj.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {

}
