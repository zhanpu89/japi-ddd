package top.v5it.japi.ddd.example.order.test;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import org.apache.ibatis.cursor.Cursor;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.support.TransactionTemplate;
import top.v5it.japi.ddd.core.dao.impl.BasicDaoJdbcImpl;
import top.v5it.japi.ddd.core.dao.impl.Wrapper;
import top.v5it.japi.ddd.core.dao.impl.wrapper.SqlWrapper;
import top.v5it.japi.ddd.core.dao.impl.wrapper.WrapperFactory;
import top.v5it.japi.ddd.example.order.entity.Order;
import top.v5it.japi.ddd.example.order.entity.OrderDetail;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * @author zhanpu
 * @date 2023/12/4
 */
@RunWith(SpringRunner.class)
@SpringBootTest
public class OrderDaoTest {

    @Autowired
    private BasicDaoJdbcImpl basicDaoJdbc;
    @Autowired
    private TransactionTemplate transactionTemplate;

    @Test
    public void test_right_join() {
        final Wrapper<Order> w = WrapperFactory
                .createSqlWrapper(new Order())
                .leftJoin(new OrderDetail())
                .on(Order::getId, OrderDetail::getOrder_id)
                .and(Order::getTotal_amount, OrderDetail::getQuantity)
                .rightJoin(new Order())
                .on(Order::getId, Order::getId)
                .between(Order::getId, 1720017491117346816L, 1725381989843996672L);
        final List<Order> execute = basicDaoJdbc.execute(w);
        System.out.println(execute);
    }

    @Test
    public void test_left_join() {
        final Wrapper<Order> w = WrapperFactory.createSqlWrapper(new Order())
                .leftJoin(new Order())
                .on(Order::getId, Order::getId)
                .and(Order::getTotal_amount, Order::getId)
                .and(Order::getOrder_date, Order::getOrder_date);
        final List<Order> execute = basicDaoJdbc.execute(w);
        System.out.println(execute);
    }

    @Test
    public void test_basic() {
        final Wrapper<Order> w = WrapperFactory.createSqlWrapper(new Order())
                .eq(Order::getId, 1720017491117346816L)
                .isNull(Order::getOrder_date)
                .not(Order::getId, Arrays.asList(1720017491117346816L, 1725381989843996672L, 1725381989843996673L, 1725381989843996674L))
                .gt(Order::getTotal_amount, 1000);
        final List<Order> execute = basicDaoJdbc.execute(w);
        System.out.println(execute);
    }

    @Test
    public void test_exists() {
        final Wrapper<Order> wrapper = WrapperFactory.createSqlWrapper(new Order())
                .exists(SqlWrapper.createSubSqlWrapper(new OrderDetail())
                        .ne(OrderDetail::getOrder_id, 1)
                        .ref(OrderDetail::getOrder_id, Order::getId));
        final List<Order> execute = basicDaoJdbc.execute(wrapper);
        System.out.println(execute);
    }

    @Test
    public void test_in() {
        final Wrapper<Order> wrapper = WrapperFactory.createSqlWrapper(new Order())
                .in(Order::getId, SqlWrapper.createSubSqlWrapper(new OrderDetail())
                        .select(OrderDetail::getOrder_id)
                        .ne(OrderDetail::getOrder_id, 1))
                .eq(Order::getMember_id, 1);
        final List<Order> execute = basicDaoJdbc.execute(wrapper);
        System.out.println(execute);
    }

    @Test
    public void test_select() {
        final Wrapper<Order> wrapper = WrapperFactory.createSqlWrapper(new Order())
                .select(Order::getId)
                .select(Order::getTotal_amount)
                .select(Order::getOrder_date);
        final List<Order> execute = basicDaoJdbc.execute(wrapper);
        System.out.println(execute);
    }

    @Test
    public void test_stream() {
        transactionTemplate.execute(trStatus -> {
//            final List<Order> orders = basicDaoJdbc.cursorAll(new Order(), t -> t.getTotal_amount().compareTo(NumberUtil.toBigDecimal("10")) > 0);
            try (final Cursor<Map<String, Object>> maps = basicDaoJdbc.cursorAll(new Order())) {
                maps.forEach(map -> {
                    final Order order = BeanUtil.mapToBean(map, Order.class, false, CopyOptions.create());
                    if (order.getId().equals(1725410698021965824L)) System.out.println(order);
                });
            } catch (Exception e) {

            }
            return Boolean.TRUE;
        });

    }

    @Test
    public void test_one() {
        final Order order = new Order().setId(1725410698021965824L);
        final Optional<Order> optional = basicDaoJdbc.one(WrapperFactory.createSqlWrapper(order).eq(Order::getId));
        optional.ifPresent(System.out::println);
    }
}
