package demo.ss15_4.service;

import demo.ss15_4.exception.InvalidDiscountException;
import demo.ss15_4.exception.ProductNotFoundException;
import demo.ss15_4.model.Status;
import demo.ss15_4.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    @Transactional
    public int applyBlackFridayDiscount(String categoryName, Double discountPercentage) {
        if (discountPercentage == null || discountPercentage <= 0 || discountPercentage > 100) throw new InvalidDiscountException("Phần trăm giảm giá phải nằm trong khoảng từ 0 đến 100.");

        if (categoryName == null || categoryName.trim().isEmpty()) throw new IllegalArgumentException("Tên danh mục không được để trống.");

        int updatedRows = productRepository.applyDiscountByCategory(categoryName.trim(), discountPercentage, Status.ACTIVE );

        if (updatedRows == 0) throw new ProductNotFoundException("Không tìm thấy sản phẩm ACTIVE nào trong danh mục: " + categoryName);

        return updatedRows;
    }
}
