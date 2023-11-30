package top.v5it.japi.core.test;

import org.junit.Test;
import top.v5it.japi.ddd.core.dao.impl.wrapper.StatisticsWrapper;
import top.v5it.japi.ddd.core.dao.impl.wrapper.WrapperFactory;

/**
 * @author zhanpu
 * @date 2023/3/31
 */
public class StatisticsWrapperTest {

    @Test
    public void test() {
        final TestEntity testEntity = new TestEntity();
        testEntity.setName("jack");

        final StatisticsWrapper wrapper = WrapperFactory.ofS(testEntity);
        wrapper.having(() -> "count(sex) > 30").eq("name", "jack").asc("name");
    }
}
