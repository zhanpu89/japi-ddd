package top.v5it.japi.ddd.core.dao.impl.wrapper;

import top.v5it.japi.ddd.core.dao.impl.Wrapper;

/**
 * 包装sql
 *
 * @author zhanpu
 * @date 2023/11/15
 */
public class SqlWrapper<T, W extends SqlWrapper<T, W>> extends Wrapper<T> {

    @SuppressWarnings("unchecked")
    protected final W wrapper = (W) this;

    private String sql;

    protected SqlWrapper(T entity) {
        super(entity);
    }

    public W sql(String sql) {
        this.sql = sql;
        return wrapper;
    }

    @Override
    protected String getSql() {
        return this.sql;
    }
}
