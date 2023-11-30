package top.v5it.japi.core.test;

import lombok.Getter;
import lombok.Setter;
import top.v5it.japi.ddd.core.entity.Entity;

/**
 * @author zhanpu
 * @date 2023/3/31
 */
@Setter
@Getter
public class TestEntity extends Entity<Long> {

    private static final long serialVersionUID = 6400588559335287444L;
    private Long id;
    private String name;
}
