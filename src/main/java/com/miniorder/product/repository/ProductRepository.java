package com.miniorder.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;




import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.miniorder.product.entity.Product;

public interface ProductRepository
        extends JpaRepository<Product, Long> 
{
	
	
	
	// stock decress krne ke liye he ye (-) sign 
	@Modifying
	@Query("""
	    UPDATE Product p
	    SET p.stockQuantity = p.stockQuantity - :quantity
	    WHERE p.id = :productId
	    AND p.stockQuantity >= :quantity
	""")
	int decreaseStock(
	        @Param("productId") Long productId,
	        @Param("quantity") Integer quantity
	);
	
	
	//stock incress krne ke liye (+) sign 
	
	@Modifying
	@Query("""
	    UPDATE Product p
	    SET p.stockQuantity = p.stockQuantity + :quantity
	    WHERE p.id = :productId
	""")
	int increaseStock(
	        @Param("productId") Long productId,
	        @Param("quantity") Integer quantity
	);
	
}