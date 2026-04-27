package demo.ss15_4.repository;

import demo.ss15_4.model.Product;
import demo.ss15_4.model.Status;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Transactional
    @Query("""
            update Product p
            set p.price = p.price * (1 - :discountPercentage / 100.0)
            where p.category.name = :categoryName and p.status = :status
           """)
    int applyDiscountByCategory(
            @Param("categoryName") String categoryName,
            @Param("discountPercentage") Double discountPercentage,
            @Param("status") Status status
    );
}