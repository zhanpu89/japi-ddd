package top.v5it.japi.ddd.core.service;

/**
 * @author zhanpu
 * @date 2023/3/13
 */
@FunctionalInterface
public interface Filter {

    boolean test();
}
