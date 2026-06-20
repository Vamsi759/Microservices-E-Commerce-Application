package ap.product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.cloud.netflix.eureka.EnableEurekaClient;

@SpringBootApplication
//@EnableEurekaClient   // ✅ IMPORTANT

public class MainRun {

    public static void main(String[] args) {
        SpringApplication.run(MainRun.class, args);
        System.out.println("PRODUCT SERVICE RUNNING...");
    }
}