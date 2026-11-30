package ma.ebank.ws;

import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CxfConfig {

    @Bean
    public EndpointImpl endpoint(Bus bus, EBankService service) {
        EndpointImpl endpoint = new EndpointImpl(bus, service);
        endpoint.publish("/EBank");
        return endpoint;
    }
}
