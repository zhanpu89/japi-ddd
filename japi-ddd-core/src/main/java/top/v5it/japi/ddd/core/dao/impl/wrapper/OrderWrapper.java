package top.v5it.japi.ddd.core.dao.impl.wrapper;

import cn.hutool.core.util.StrUtil;
import top.v5it.japi.ddd.core.dao.impl.Order;
import top.v5it.japi.ddd.core.dao.impl.Wrapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 排序包装
 *
 * @author zhanpu
 * @date 2023/4/3
 */
public class OrderWrapper<T, W extends OrderWrapper<T, W>> extends Wrapper<T> {

    @SuppressWarnings("unchecked")
    protected final W wrapper = (W) this;
    private final List<Order> orders;

    protected OrderWrapper(T entity) {
        super(entity);
        this.orders = new ArrayList<>();
    }

    /**
     * "ASC"按字段升序
     *
     * @param column
     * @return
     */
    public W asc(String column) {
        Optional.ofNullable(column)
                .filter(StrUtil::isNotBlank).ifPresent(t -> addOrder(Order.asc(t)));
        return wrapper;
    }

    /**
     * "DESC"按字段降序
     *
     * @param column
     * @return
     */
    public W desc(String column) {
        Optional.ofNullable(column)
                .filter(StrUtil::isNotBlank).ifPresent(t -> addOrder(Order.desc(t)));
        return wrapper;
    }

    /**
     * 添加排序
     *
     * @param order
     */
    private void addOrder(Order order) {
        this.orders.add(order);
        final String collect = this.orders.stream()
                .map(Order::toString).collect(Collectors.joining(", "));
        addSegment("order", String.format("ORDER BY %s", collect));
    }
}
