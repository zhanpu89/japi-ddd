package top.v5it.japi.ddd.example.account.test;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.support.TransactionTemplate;
import top.v5it.japi.ddd.core.dao.impl.BasicDaoJdbcImpl;
import top.v5it.japi.ddd.core.dao.impl.Wrapper;
import top.v5it.japi.ddd.core.dao.impl.wrapper.WrapperFactory;
import top.v5it.japi.ddd.core.service.QueryService;
import top.v5it.japi.ddd.example.account.entity.Account;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author zhanpu
 * @date 2023/3/13
 */
@RunWith(SpringRunner.class)
@SpringBootTest
public class AccountDaoTest {

    @Autowired
    private BasicDaoJdbcImpl basicDaoJdbc;
    @Autowired
    private TransactionTemplate transactionTemplate;
    @Autowired
    private QueryService queryService;

    @Test
    public void sqlTest() {
//        final Wrapper<Account> sql = WrapperFactory.ofSQL(new Account()).sql("UPDATE `account` SET `user_id` = 'jack' WHERE `id` = 2");
        final Wrapper<HashMap<String, Object>> sql = WrapperFactory.createSqlWrapper(new HashMap<String, Object>()).sql("SELECT * FROM `account` WHERE `id` = 2");
        final List<HashMap<String, Object>> mapList = basicDaoJdbc.execute(sql);
        System.out.println(mapList);
    }

    @Test
    public void streamTest() {
        transactionTemplate.execute(e -> {
            final List<Account> admin = basicDaoJdbc.cursorAll(new Account(), t -> t.getUser_id().equals("admin"));
            System.out.println(admin);
            return Boolean.TRUE;
        });
    }

    @Test
    public void wrapperTest() {

//        final QueryConditionWrapper wrapper = QueryConditionWrapper.ofQ(new Account())
//                .gt("id", 1);
//                .not("id", () -> "select id from account");
//                .in("id", Arrays.asList(1, 2, 3));
//                .isNull("user_id");
//                .or(() -> "`user_id` = 'admin' OR `user_id` = 'test'");
//                .exists(()->"select 1");
//                .notLike("user_id", "te");
//                .exists(() -> "select 1").desc("user_id");
//                .notBetween("create_time", LocalDateTime.parse("2022-09-07T23:53:01"), LocalDateTime.parse("2022-09-19T13:49:05"));

        final Wrapper<Account> wrapper = WrapperFactory.createQueryConditionWrapper(new Account())
//                .in("id", null)
                .notBetween(Account::getCreate_time, LocalDateTime.parse("2022-09-07T23:53:01"), LocalDateTime.parse("2022-09-19T13:49:05"))
                .desc(Account::getId);
        final List<Account> accounts = basicDaoJdbc.loadAllByCondition(wrapper);
        System.out.println(accounts);
//        "".contains()
    }

    @Test
    public void statisticsTest() {
        final Wrapper<Account> wrapper = WrapperFactory.createStatisticsWrapper(new Account())
                .max(Account::getMoney, "maxMoney")
                .min(Account::getMoney, "minMoney")
                .lt(Account::getId, 10)
                .group(Account::getUser_id);
        final List<Map<String, Object>> combination = basicDaoJdbc.loadAllByCombination(wrapper);
        System.out.println(combination);
    }

    @Test
    public void combTest() {
        final Wrapper<Account> wrapper = WrapperFactory.createColumnWrapper(new Account())
                .column(Account::getMoney)
                .column(Account::getUser_id)
                .lt(Account::getId, 10)
                .desc(Account::getId);
        final List<Map<String, Object>> combination = basicDaoJdbc.loadAllByCombination(wrapper);
        System.out.println(combination);
    }

    private static void test_arr(String... arr) {
        final List<String> list = Arrays.asList(arr);
    }

}
