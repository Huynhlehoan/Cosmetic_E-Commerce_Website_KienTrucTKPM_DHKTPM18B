package iuh.fit.se.cosmeticsecommercebackend.product.repository;

import iuh.fit.se.cosmeticsecommercebackend.product.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
