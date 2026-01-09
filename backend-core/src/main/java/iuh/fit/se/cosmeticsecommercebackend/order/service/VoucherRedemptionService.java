package iuh.fit.se.cosmeticsecommercebackend.order.service;

import iuh.fit.se.cosmeticsecommercebackend.user.Customer;
import iuh.fit.se.cosmeticsecommercebackend.order.Voucher;
import iuh.fit.se.cosmeticsecommercebackend.order.VoucherRedemption;
import java.util.List;
import java.util.Optional;

public interface VoucherRedemptionService {
    List<VoucherRedemption> getAll();
    Optional<VoucherRedemption> findById(Long id);
    VoucherRedemption create(VoucherRedemption redemption);
    VoucherRedemption update(Long id, VoucherRedemption redemption);
    void delete(Long id);
//thêm
    long countByVoucher(Voucher voucher);
    long countByVoucherAndCustomer(Voucher voucher, Customer customer);
}
