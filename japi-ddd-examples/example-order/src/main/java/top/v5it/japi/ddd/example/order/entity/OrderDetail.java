package top.v5it.japi.ddd.example.order.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import top.v5it.japi.ddd.core.entity.Entity;
import top.v5it.japi.ddd.example.domain.proxy.ProductVO;

/**
 * @author zhanpu
 * @date 2023/10/26
 */
@Setter
@Getter
@Accessors(chain = true)
public class OrderDetail extends Entity<Long> {
    private static final long serialVersionUID = 661477705641915766L;
    private Long id;
    private Long order_id;
    private Long product_id;
    private Integer quantity;
    private ProductVO product;
}
