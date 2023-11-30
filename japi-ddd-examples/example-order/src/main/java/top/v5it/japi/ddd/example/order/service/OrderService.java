package top.v5it.japi.ddd.example.order.service;

import top.v5it.japi.ddd.example.order.entity.Order;

/**
 * @author zhanpu
 * @date 2023/10/26
 */
public interface OrderService {

    String SERVICE_NAME = "orderService";

    void add(Order entity);

    Order searchById(Long id);
}
