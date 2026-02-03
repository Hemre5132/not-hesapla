package servi.starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = "servi")
@SpringBootApplication
public class NotHesaplaApplication {

    public static void main(String[] args) {
        SpringApplication.run(NotHesaplaApplication.class, args);
    }

}
