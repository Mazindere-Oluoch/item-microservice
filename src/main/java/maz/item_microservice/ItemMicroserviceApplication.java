package maz.item_microservice;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class ItemMicroserviceApplication implements CommandLineRunner {
    /*NOTE:
    - CommandLineRunner allows you to execute code automatically after the Spring Boot application has started &
     its application context has been initialized.
You implement its run() method. use cases include:
- DB initialization e.g. insert default roles, admin users or sys configs
- Microservice discovery
- loading initial data e.g. sample products, countries into DB
- start up validation e.g. check 4 required configs, external API's

- cache & scheduled tasks initialization
    * */
    private final ManagementService ms;

    public static void main(String[] args) {
        SpringApplication.run(ItemMicroserviceApplication.class, args);
    }

    @Override
    public void run(String... args) {
        ms.discoverMicroService();
    }

}
