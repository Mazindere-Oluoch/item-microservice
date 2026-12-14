package maz.item_microservice;

import com.netflix.appinfo.InstanceInfo;
import com.netflix.discovery.EurekaClient;
import org.springframework.stereotype.Service;

@Service
public class ManagementService {
    private final EurekaClient eurekaClient;

    public ManagementService(EurekaClient eurekaClient) {
        this.eurekaClient = eurekaClient;
    }

/*  using getNextServerFromEureka() to pull information about another running client service.
* getNextServerFromEureka(String appName, boolean secure)- accepts 2 args:
- appName: The registered service name, matching spring.application.name.
- secure: Whether to retrieve the secure HTTPS service URL.
* NB: RestTemplate is more convenient, this is only for programmatically purposes
 */

    public void discoverMicroService() {
        InstanceInfo instanceInfo = eurekaClient.getNextServerFromEureka(
                "USER-MICROSERVICE",
                false
        );

        System.out.println("* USER MICROSERVICE INFO: \nHost: " + instanceInfo.getHostName());
        System.out.println("Port: " + instanceInfo.getPort());
        System.out.println("Service URL: " + instanceInfo.getHomePageUrl());
    }
}
