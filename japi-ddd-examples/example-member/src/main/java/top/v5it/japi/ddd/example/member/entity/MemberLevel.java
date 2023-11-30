package top.v5it.japi.ddd.example.member.entity;

import lombok.Getter;
import lombok.Setter;
import top.v5it.japi.ddd.core.entity.Entity;

/**
 * 会员等级表
 *
 * @author zhanpu
 * @date 2023/10/26
 */
@Setter
@Getter
public class MemberLevel extends Entity<Long> {
    private static final long serialVersionUID = 2755891693957248424L;
    private Long id;
    private String level_name;
    private String level_description;
    private Integer min_points;

}
