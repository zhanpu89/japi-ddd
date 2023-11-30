package top.v5it.japi.ddd.example.member.entity;

import lombok.Getter;
import lombok.Setter;
import top.v5it.japi.ddd.core.entity.Entity;

import java.time.LocalDateTime;
import java.time.ZoneId;

/**
 * 会员
 *
 * @author zhanpu
 * @date 2023/10/26
 */
@Setter
@Getter
public class Member extends Entity<Long> {
    private static final long serialVersionUID = 3585655846551012431L;
    private Long id;
    private String username;
    private String password;
    private String email;
    private String phone;
    private LocalDateTime registration_date;
    private Integer total_points;
}
