package ap.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@EnableFeignClients
public class MainRunOrderService{
	public static void main(String[] args) {
		SpringApplication.run(MainRunOrderService.class, args);

		String ap = 3450 + "";
		String aps = new StringBuilder(ap).reverse().toString();
		System.out.println(Integer.parseInt(aps) + 2);

	}

	
}