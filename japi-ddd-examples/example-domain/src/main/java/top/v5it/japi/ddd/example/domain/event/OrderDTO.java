package top.v5it.japi.ddd.example.domain.event;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author zhanpu
 * @date 2023/11/17
 */
@Data
public class OrderDTO {

    private Long member_id;
    private BigDecimal total_amount;
    private Integer type;
}
