package top.v5it.japi.ddd.example.account;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ImportResource;

/**
 * @author zhanpu
 * @date 2023/3/8
 */
@SpringBootApplication
@ImportResource("classpath:applicationContext-service.xml")
public class AccountApp {

    public static void main(String[] args) {
        SpringApplication.run(AccountApp.class, args);
    }
}
