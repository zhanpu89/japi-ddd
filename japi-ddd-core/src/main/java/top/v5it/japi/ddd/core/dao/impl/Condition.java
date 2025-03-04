package top.v5it.japi.ddd.core.dao.impl;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 条件参数
 *
 * @author zhanpu
 * @date 2023/3/14
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class Condition implements Serializable {

    private static final long serialVersionUID = -24903429850827761L;
    private String column;
    private String keyword;
    private Object first;
    private Object next;
    private String segment;
}
