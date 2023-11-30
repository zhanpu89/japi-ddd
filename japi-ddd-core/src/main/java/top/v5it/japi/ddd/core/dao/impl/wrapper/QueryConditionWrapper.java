package top.v5it.japi.ddd.core.dao.impl.wrapper;

import cn.hutool.core.lang.Assert;
import top.v5it.japi.ddd.core.dao.impl.Condition;
import top.v5it.japi.ddd.core.dao.impl.SqlKeyword;
import top.v5it.japi.ddd.core.exception.QueryException;

import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Supplier;

/**
 * 查询条件包装
 *
 * @author zhanpu
 * @date 2023/4/3
 */
public class QueryConditionWrapper<T, W extends QueryConditionWrapper<T, W>> extends OrderWrapper<T, W> {

    protected QueryConditionWrapper(T entity) {
        super(entity);
    }

    /**
     * "="等于条件
     *
     * @param column
     * @param value
     * @return
     */
    public W eq(String column, Object value) {
        return this.appendSegment(column, SqlKeyword.EQ, value);
    }

    /**
     * "<>"不等于条件
     *
     * @param column
     * @param value
     * @return
     */
    public W ne(String column, Object value) {
        return this.appendSegment(column, SqlKeyword.NE, value);
    }

    /**
     * ">"大于条件
     *
     * @param column
     * @param value
     * @return
     */
    public W gt(String column, Object value) {
        return this.appendSegment(column, SqlKeyword.GT, value);
    }

    /**
     * "<"小于条件
     *
     * @param column
     * @param value
     * @return
     */
    public W lt(String column, Object value) {
        return this.appendSegment(column, SqlKeyword.LT, value);
    }

    /**
     * ">="大于等于条件
     *
     * @param column
     * @param value
     * @return
     */
    public W ge(String column, Object value) {
        return this.appendSegment(column, SqlKeyword.GE, value);
    }

    /**
     * "<="小于等于条件
     *
     * @param column
     * @param value
     * @return
     */
    public W le(String column, Object value) {
        return this.appendSegment(column, SqlKeyword.LE, value);
    }

    /**
     * "LIKE"模糊匹配
     *
     * @param column
     * @param value
     * @return
     */
    public W like(String column, Object value) {
        return this.appendSegment(column, SqlKeyword.LIKE, "%" + value + "%");
    }

    /**
     * "NOT LIKE"模糊匹配
     *
     * @param column
     * @param value
     * @return
     */
    public W notLike(String column, Object value) {
        return this.appendSegment(column, SqlKeyword.NOT_LIKE, "%" + value + "%");
    }

    /**
     * "LIKE"模糊匹配，左模式
     *
     * @param column
     * @param value
     * @return
     */
    public W likeLeft(String column, Object value) {
        return this.appendSegment(column, SqlKeyword.LIKE, "%" + value);
    }

    /**
     * "LIKE"模糊匹配，右模式
     *
     * @param column
     * @param value
     * @return
     */
    public W likeRight(String column, Object value) {
        return this.appendSegment(column, SqlKeyword.LIKE, value + "%");
    }

    /**
     * "IN"包含条件
     *
     * @param column
     * @param value
     * @return
     */
    public W in(String column, Object value) {
        return this.appendSegmentLeft(column, SqlKeyword.IN, value);
    }

    /**
     * "NOT IN"不包含条件
     *
     * @param column
     * @param value
     * @return
     */
    public W not(String column, Object value) {
        return this.appendSegmentLeft(column, SqlKeyword.NOT_IN, value);
    }

    /**
     * 全部"="匹配
     *
     * @param param
     * @return
     */
    public W allEq(Map<String, Object> param) {
        param.forEach(this::eq);
        return wrapper;
    }

    /**
     * "IS NULL"字段为空条件
     *
     * @param column
     * @return
     */
    public W isNull(String column) {
        return this.appendSegment(column, SqlKeyword.IS_NULL);
    }

    /**
     * "OR"或者条件
     *
     * @param supplier 自行构造“OR”条件语句
     * @return
     */
    public W or(Supplier<String> supplier) {
        return this.appendSegment(SqlKeyword.OR, supplier);
    }

    /**
     * "EXISTS"条件
     *
     * @param supplier 自行构造"EXISTS"条件语句
     * @return
     */
    public W exists(Supplier<String> supplier) {
        return this.appendSegment(SqlKeyword.EXISTS, supplier);
    }

    /**
     * "NOT EXISTS"条件
     *
     * @param supplier 自行构造"NOT EXISTS"条件语句
     * @return
     */
    public W notExists(Supplier<String> supplier) {
        return this.appendSegment(SqlKeyword.NOT_EXISTS, supplier);
    }

    /**
     * "IN"包含条件
     *
     * @param column
     * @param supplier 自行构造"IN"条件语句
     * @return
     */
    public W in(String column, Supplier<String> supplier) {
        return this.appendSegment(column, SqlKeyword.IN, supplier);
    }

    /**
     * "NOT IN"不包含条件
     *
     * @param column
     * @param supplier 自行构造"NOT IN"条件语句
     * @return
     */
    public W not(String column, Supplier<String> supplier) {
        return this.appendSegment(column, SqlKeyword.NOT_IN, supplier);
    }

    /**
     * "IS NOT NULL"字段不为空条件
     *
     * @param column
     * @return
     */
    public W isNotNull(String column) {
        return this.appendSegment(column, SqlKeyword.IS_NOT_NULL);
    }

    /**
     * "BETWEEN"区间条件
     *
     * @param column
     * @param first
     * @param next
     * @return
     */
    public W between(String column, Object first, Object next) {
        Assert.notNull(first, () -> new QueryException("[" + SqlKeyword.BETWEEN + "]，参数[first]不能为空"));
        Assert.notNull(next, () -> new QueryException("[" + SqlKeyword.BETWEEN + "]，参数[next]不能为空"));
        return this.appendSegment(column, SqlKeyword.BETWEEN, first, next);
    }

    /**
     * "NOT BETWEEN"区间之外条件
     *
     * @param column
     * @param first
     * @param next
     * @return
     */
    public W notBetween(String column, Object first, Object next) {
        Assert.notNull(first, () -> new QueryException("[" + SqlKeyword.BETWEEN + "]，参数[first]不能为空"));
        Assert.notNull(next, () -> new QueryException("[" + SqlKeyword.BETWEEN + "]，参数[next]不能为空"));
        return this.appendSegment(column, SqlKeyword.NOT_BETWEEN, first, next);
    }

    private String segment(String column, SqlKeyword keyword) {
        return String.format("`%s` %s", column, keyword.getKeyword());
    }

    private BiFunction<String, String, String> segment(SqlKeyword keyword) {
        return (column, segment) -> {
            switch (keyword) {
                case OR:
                    return String.format("(%s)", segment);
                case EXISTS:
                case NOT_EXISTS:
                    return String.format("%s (%s)", keyword.getKeyword(), segment);
                case IN:
                case NOT_IN:
                    return String.format("`%s` %s (%s)", column, keyword.getKeyword(), segment);
                case IS_NULL:
                case IS_NOT_NULL:
                case LIKE:
                case NOT_LIKE:
                case BETWEEN:
                case NOT_BETWEEN:
                case EQ:
                case NE:
                case GT:
                case LT:
                case GE:
                case LE:
                    return this.segment(column, keyword);
                default:
                    return "";
            }
        };
    }

    private W appendSegment(SqlKeyword keyword, Supplier<String> supplier) {
        return this.appendSegment(null, keyword, supplier, null);
    }

    private W appendSegment(String column, SqlKeyword keyword) {
        return appendSegment(column, keyword, () -> null);
    }

    private W appendSegment(String column, SqlKeyword keyword, Object... value) {
        Assert.notBlank(column, () -> new QueryException("[" + keyword + "]，参数[column]不能为空"));
        if (Objects.isNull(value)) return wrapper;
        return appendSegment(column, keyword, () -> null, value);
    }

    private W appendSegment(String column, SqlKeyword keyword, Supplier<String> supplier) {
        Assert.notBlank(column, () -> new QueryException("[" + keyword + "]，参数[column]不能为空"));
        return appendSegment(column, keyword, supplier, null);
    }

    private W appendSegment(String column, SqlKeyword keyword, Supplier<String> supplier, Object... value) {
        Assert.notNull(supplier, () -> new QueryException("[" + keyword + "]，参数[supplier]不能为空"));
        final String segment = segment(keyword).apply(column, supplier.get());
        final Condition condition = new Condition().setSegment(segment);
        if (value != null && value.length == 1) condition.setFirst(value[0]);
        else if (value != null && value.length == 2) condition.setFirst(value[0]).setNext(value[1]);
        addCondition(condition);
        return wrapper;
    }

    private W appendSegmentLeft(String column, SqlKeyword keyword, Object first) {
        Assert.notBlank(column, () -> new QueryException("[" + keyword + "]，参数[column]不能为空"));
        final Condition condition = new Condition()
                .setSegment(this.segment(column, keyword)).setKeyword(keyword.getKeyword()).setFirst(first);
        addCondition(condition);
        return wrapper;
    }
}
