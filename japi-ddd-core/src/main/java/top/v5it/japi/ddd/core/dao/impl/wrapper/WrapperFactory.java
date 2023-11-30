package top.v5it.japi.ddd.core.dao.impl.wrapper;

/**
 * 工厂类，创建wrapper
 *
 * @author zhanpu
 * @date 2023/5/12
 */
public abstract class WrapperFactory {

    private WrapperFactory() {
        throw new UnsupportedOperationException();
    }

    public static <T, W extends ColumnWrapper<T, W>> ColumnWrapper<T, W> ofC(T entity) {
        return new ColumnWrapper<>(entity);
    }

    public static <T, W extends StatisticsWrapper<T, W>> StatisticsWrapper<T, W> ofS(T entity) {
        return new StatisticsWrapper<>(entity);
    }

    public static <T, W extends QueryConditionWrapper<T, W>> QueryConditionWrapper<T, W> ofQ(T entity) {
        return new QueryConditionWrapper<>(entity);
    }

    public static <T, W extends SqlWrapper<T, W>> SqlWrapper<T, W> ofSQL(T entity) {
        return new SqlWrapper<>(entity);
    }

}
