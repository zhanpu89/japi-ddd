package top.v5it.japi.ddd.example.points;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ImportResource;

/**
 * Hello world!
 */
@SpringBootApplication
@EnableDiscoveryClient
@ImportResource("classpath:applicationContext-service.xml")
public class PointsApp {
    public static void main(String[] args) {
        SpringApplication.run(PointsApp.class, args);
    }
}
