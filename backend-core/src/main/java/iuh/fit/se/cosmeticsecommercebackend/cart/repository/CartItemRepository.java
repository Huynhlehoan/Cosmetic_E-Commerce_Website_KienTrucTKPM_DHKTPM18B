package iuh.fit.se.cosmeticsecommercebackend.cart.repository;

import iuh.fit.se.cosmeticsecommercebackend.cart.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByCart_Id(Long cartId);
}
