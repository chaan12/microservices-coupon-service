package coupon.couponservice;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import coupon.modules.Coupon.dto.CouponDto;

@RestController
@RequestMapping("/coupons")
public class CouponController {

    // Endpoint 1
    @GetMapping("/getCoupon/{code}")
    public CouponDto getCoupon(@PathVariable String code) {
        return CouponDto.builder()
                .id("1")
                .code(code)
                .discount(10.0)
                .description("Coupon Description")
                .createdAt(LocalDateTime.now())
                .build();
    }

    // ✅ Endpoint 2
    @GetMapping("/all")
    public List<CouponDto> getAllCoupons() {
        return List.of(
                CouponDto.builder()
                        .id("1")
                        .code("ABC")
                        .discount(10.0)
                        .description("Discount 10%")
                        .createdAt(LocalDateTime.now())
                        .build(),
                CouponDto.builder()
                        .id("2")
                        .code("XYZ")
                        .discount(20.0)
                        .description("Discount 20%")
                        .createdAt(LocalDateTime.now())
                        .build()
        );
    }
}