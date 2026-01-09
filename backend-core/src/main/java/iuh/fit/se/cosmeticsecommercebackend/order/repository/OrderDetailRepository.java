package iuh.fit.se.cosmeticsecommercebackend.order.repository;

import iuh.fit.se.cosmeticsecommercebackend.order.Order;
import iuh.fit.se.cosmeticsecommercebackend.order.OrderDetail;
import iuh.fit.se.cosmeticsecommercebackend.product.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {
    //tim chi tiet don hang thuoc 1 order
    List<OrderDetail> findByOrder(Order order);
    //tim chi tiet don hang dua vao bien the sp: dung khi bao cao doanh so/so luong ban ra cua 1 bien the
    List<OrderDetail> findByProductVariant(ProductVariant productVariant);

}
