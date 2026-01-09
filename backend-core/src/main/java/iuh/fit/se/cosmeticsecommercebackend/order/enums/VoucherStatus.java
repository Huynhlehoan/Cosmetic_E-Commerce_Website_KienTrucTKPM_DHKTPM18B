package iuh.fit.se.cosmeticsecommercebackend.order.enums;
/**
 * trạng thái mã giảm giá
 */
public enum VoucherStatus {
    UPCOMING, //chưa tới thời gian bắt đầu
    ACTIVE, //đang hiệu lực
    EXPIRED,//hết hạn
    DISABLED// admin tắt
}
