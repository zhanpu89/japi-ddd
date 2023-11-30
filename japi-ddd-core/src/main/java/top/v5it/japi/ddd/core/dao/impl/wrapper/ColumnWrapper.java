package top.v5it.japi.ddd.core.dao.impl.wrapper;

/**
 * 列包装
 *
 * @author zhanpu
 * @date 2023/4/3
 */
public class ColumnWrapper<T, W extends ColumnWrapper<T, W>> extends QueryConditionWrapper<T, W> {

    protected ColumnWrapper(T entity) {
        super(entity);
    }

    public W column(String column) {
        addColumnSegments(String.format("`%s`", column));
        return wrapper;
    }
}
