package iuh.fit.se.cosmeticsecommercebackend.order.repository;

import iuh.fit.se.cosmeticsecommercebackend.user.Customer;
import iuh.fit.se.cosmeticsecommercebackend.order.Voucher;
import iuh.fit.se.cosmeticsecommercebackend.order.VoucherRedemption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VoucherRedemptionRepository
        extends JpaRepository<VoucherRedemption, Long> {

    long countByVoucher(Voucher voucher);

    long countByVoucherAndCustomer(Voucher voucher, Customer customer);
}
