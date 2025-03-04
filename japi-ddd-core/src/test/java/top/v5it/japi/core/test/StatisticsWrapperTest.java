package top.v5it.japi.core.test;

import org.junit.Test;
import top.v5it.japi.ddd.core.dao.impl.Wrapper;
import top.v5it.japi.ddd.core.dao.impl.wrapper.StatisticsWrapper;
import top.v5it.japi.ddd.core.dao.impl.wrapper.WrapperFactory;

/**
 * @author zhanpu
 * @date 2023/3/31
 */
public class StatisticsWrapperTest {

    @Test
    public void test() {
        final TestEntity testEntity = new TestEntity().setName("jack");

        final Wrapper<TestEntity> wrapper = WrapperFactory.createStatisticsWrapper(testEntity)
                .having(() -> "count(sex) > 30")
                .eq(TestEntity::getName)
                .asc(TestEntity::getName);

        final Wrapper<TestEntity> jack = WrapperFactory.createSqlWrapper(testEntity)
                .eq(TestEntity::getName);
    }
}
