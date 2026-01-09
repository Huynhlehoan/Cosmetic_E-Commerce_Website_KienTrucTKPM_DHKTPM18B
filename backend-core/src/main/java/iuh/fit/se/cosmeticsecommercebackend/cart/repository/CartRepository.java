package iuh.fit.se.cosmeticsecommercebackend.cart.repository;

import iuh.fit.se.cosmeticsecommercebackend.cart.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    // Tìm giỏ hàng dựa trên ID khách hàng
    Optional<Cart> findByCustomer_Id(Long customerId);
}
