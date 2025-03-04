package top.v5it.japi.ddd.example.account.test;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.StopWatch;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.log.Log;
import cn.hutool.log.LogFactory;
import org.apache.ibatis.cursor.Cursor;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.support.TransactionTemplate;
import top.v5it.japi.ddd.core.dao.impl.BasicDaoJdbcImpl;
import top.v5it.japi.ddd.core.dao.impl.Wrapper;
import top.v5it.japi.ddd.core.dao.impl.wrapper.WrapperFactory;
import top.v5it.japi.ddd.example.account.entity.ObuBlackList;

import java.io.BufferedReader;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Exchanger;
import java.util.concurrent.atomic.LongAdder;
import java.util.stream.Stream;

/**
 * @author zhanpu
 * @date 2024/1/2
 */
@RunWith(SpringRunner.class)
@SpringBootTest
public class ObuBlackListDaoTest {

    private static final Log log = LogFactory.get();
    @Autowired
    private BasicDaoJdbcImpl basicDaoJdbc;
    @Autowired
    private TransactionTemplate transactionTemplate;
    @Autowired
    private NamedParameterJdbcTemplate jdbcTemplate;

    private static final String FILENAME = "/timeshift/snapshots/2023-12-28_10-00-01/localhost/profile/remote/12/20200313/BASIC_OBUBLACKLISTDOWN_RES_15_20200313031818379.txt";

    private final Exchanger<List<ObuBlackList>> exchanger = new Exchanger<>();
    private List<ObuBlackList> full = new ArrayList<>(100);
    private List<ObuBlackList> empty = new ArrayList<>();

    @Test
    public void test_save() {

        final Thread producerThread = new Thread(() -> {
            List<ObuBlackList> current = new ArrayList<>(empty);
            long counter = 0;
            boolean first = true;
            try (final BufferedReader reader = FileUtil.getUtf8Reader(FILENAME)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (first) {
                        first = false;
                        continue;
                    }
                    final String[] arr = StrUtil.splitToArray(line, "\t");
                    final ObuBlackList obuBlackList = new ObuBlackList()
                            .setIssuer_id(arr[0])
                            .setCreation_time(LocalDateTime.parse(arr[1]))
                            .setType(Integer.valueOf(arr[2]))
                            .setObu_id(arr[3])
                            .setStatus(Integer.valueOf(arr[4]))
                            .setVersion(arr[5]);

                    current.add(obuBlackList);
                    counter++;
                    if (counter % 1000 == 0) {
                        log.info("Producer thread sends： {}", current.size());
                        current = exchanger.exchange(current);
                        log.info("Producer thread received：{}", current.size());
                    }
                }

                // 发送剩余一批数据
                if (counter % 1000 != 0) {
                    log.info("Producer thread sends： {}", current.size());
                    current = exchanger.exchange(current);
                    log.info("Producer thread received：{}", current.size());
                }

            } catch (Exception ignore) {

            }

            try {
                log.info("Producer thread sends： {}", current.size());
                current = exchanger.exchange(current);
                log.info("Producer thread received：{}", current.size());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        final Thread consumerThread = new Thread(() -> {
            List<ObuBlackList> current = new ArrayList<>(full);
            while (true) {
                try {
                    log.info("Consumer thread sends：{}", current.size());
                    current = exchanger.exchange(current);
                    log.info("Consumer thread received： {}", current.size());
                    // 没有数据退出处理
                    if (current.size() == 0) break;
                    basicDaoJdbc.jdbcInsertForList(current);
                    current.clear();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        producerThread.start();
        consumerThread.start();

        try {
            producerThread.join();
            consumerThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void test_query() {
        final StopWatch stopWatch = DateUtil.createStopWatch();
        stopWatch.start("查询");
        final Wrapper<ObuBlackList> wrapper = WrapperFactory.createSqlWrapper(new ObuBlackList());
        transactionTemplate.execute(t -> {
            try (final Cursor<Map<String, Object>> cursor = basicDaoJdbc.cursorAll(wrapper)) {
                cursor.forEach(m -> {
                    final int currentIndex = cursor.getCurrentIndex();
                    if (currentIndex % 10000 == 0) log.info("{}", currentIndex);
                    if (MapUtil.getLong(m, "id").equals(1001000L)) {
                        log.info("{}", m);
                    }
                });
            } catch (Exception ignore) {

            }
            return Boolean.TRUE;
        });
        stopWatch.stop();
        log.info("{}", stopWatch.prettyPrint());
    }

    @Test
    public void test_query1() {
        final StopWatch stopWatch = DateUtil.createStopWatch();
        stopWatch.start("查询");
        LongAdder longAdder = new LongAdder();
        try (final Stream<ObuBlackList> stream = jdbcTemplate.queryForStream("SELECT * FROM obublacklist", new HashMap<>(), new BeanPropertyRowMapper<>(ObuBlackList.class))) {
            stream.forEach(t -> {
                longAdder.increment();
                if (longAdder.longValue() % 10000 == 0) {
                    log.info("{}", longAdder.longValue());
                }
                if (t.getId().equals(1001000L)) log.info("{}", t);
            });
        }
        stopWatch.stop();
        log.info("{}", stopWatch.prettyPrint());
    }


}
