package top.v5it.japi.ddd.example.points.entity;

import lombok.Getter;
import lombok.Setter;
import top.v5it.japi.ddd.core.entity.Entity;

import java.time.LocalDateTime;

/**
 * @author zhanpu
 * @date 2023/11/8
 */
@Setter
@Getter
public class PointsRecord extends Entity<Long> {
    private static final long serialVersionUID = 5997663256014820294L;
    private Long id;
    private Long member_id;
    private Integer points;
    private String record_type;
    private LocalDateTime record_date;
}
