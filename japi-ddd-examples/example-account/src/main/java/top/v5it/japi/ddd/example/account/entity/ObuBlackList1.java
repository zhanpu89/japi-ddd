package top.v5it.japi.ddd.example.account.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import top.v5it.japi.ddd.core.entity.Entity;

import java.time.LocalDateTime;

/**
 * @author zhanpu
 * @date 2024/1/2
 */
@Setter
@Getter
@Accessors(chain = true)
public class ObuBlackList1 extends Entity<Long> {

    private static final long serialVersionUID = -3179785327764303239L;
    private Long id;
    private String issuer_id;
    private LocalDateTime creation_time;
    private Integer type;
    private String obu_id;
    private Integer status;
    private String version;
}
