package iuh.fit.se.cosmeticsecommercebackend.product.repository;

import iuh.fit.se.cosmeticsecommercebackend.product.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductVariantRepository extends JpaRepository<ProductVariant, Long> {
    List<ProductVariant> findByProductId(Long productId);
}
