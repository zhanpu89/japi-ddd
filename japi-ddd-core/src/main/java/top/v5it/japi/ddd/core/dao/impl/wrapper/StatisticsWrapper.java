package top.v5it.japi.ddd.core.dao.impl.wrapper;

import cn.hutool.core.util.ArrayUtil;
import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * 统计包装
 *
 * @author zhanpu
 * @date 2023/3/31
 */
@Slf4j
public class StatisticsWrapper<T, W extends StatisticsWrapper<T, W>> extends ColumnWrapper<T, W> {

    protected StatisticsWrapper(T entity) {
        super(entity);
    }

    private void fillSegment(String funcName, String column, String alias) {
        final String template = "%s(`%s`) AS %s";
        addColumnSegments(String.format(template, funcName, column, alias));
    }

    public W sum(String column, String alias) {
        fillSegment("SUM", column, alias);
        return wrapper;
    }

    public W count(String column, String alias) {
        fillSegment("COUNT", column, alias);
        return wrapper;
    }

    public W max(String column, String alias) {
        fillSegment("MAX", column, alias);
        return wrapper;
    }

    public W min(String column, String alias) {
        fillSegment("MIN", column, alias);
        return wrapper;
    }

    public W avg(String column, String alias) {
        fillSegment("AVG", column, alias);
        return wrapper;
    }

    public W group(String... column) {
        if (ArrayUtil.isEmpty(column)) return wrapper;
        Arrays.stream(column).forEach(this::column);
        final String collect = Arrays.stream(column)
                .collect(Collectors.joining("`, `", "`", "`"));
        final String groupBy = String.format("GROUP BY %s", collect);
        addSegment("group", groupBy);
        return wrapper;
    }

    public W having(Supplier<String> supplier) {
        final String having = String.format("HAVING %s", supplier.get());
        addSegment("having", having);
        return wrapper;
    }
}
