package net.tylerwade.arenaservice.user;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class UserClientConfig {

	@Value("${USER_SERVICE_URI}")
	private String userServiceUri;

	@Bean
	public UserClient userClient() {
		RestClient restClient = RestClient.builder().baseUrl(userServiceUri).build();
		RestClientAdapter adapter = RestClientAdapter.create(restClient);
		HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();
		return factory.createClient(UserClient.class);
	}

}