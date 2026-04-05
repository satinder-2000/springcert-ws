package demo.rowcallback;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "demo.rowcallback")
public class RowCallbackHandlerDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(RowCallbackHandlerDemoApplication.class, args);
	}

}
