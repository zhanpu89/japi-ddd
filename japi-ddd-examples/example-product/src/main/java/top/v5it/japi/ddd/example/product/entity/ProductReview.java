package top.v5it.japi.ddd.example.product.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import top.v5it.japi.ddd.core.entity.Entity;

import java.time.LocalDateTime;

/**
 * @author zhanpu
 * @date 2023/11/8
 */
@Setter
@Getter
@Accessors(chain = true)
public class ProductReview extends Entity<Long> {
    private static final long serialVersionUID = 6659691384267621405L;
    private Long id;
    private Long product_id;
    private Long member_id;
    private Integer rating;
    private String comment;
    private LocalDateTime review_date;
}
