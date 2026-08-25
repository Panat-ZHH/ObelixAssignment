package ch.bbw.obelix.webshop.client;

import ch.bbw.obelix.quarry.api.QuarryApi;
import ch.bbw.obelix.quarry.api.UnknownMenhirException;
import io.micrometer.observation.ObservationRegistry;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

/**
 * Wires up {@link QuarryApi} as an HTTP client, backed by a configurable base URL.
 * Spring Boot 4.1 no longer auto-configures a {@code WebClient.Builder} bean, so the
 * builder is created manually here, wiring in the {@link ObservationRegistry} by hand
 * so that traces still propagate through this client.
 */
@Configuration
@EnableConfigurationProperties(QuarryClientConfiguration.QuarryClientProperties.class)
public class QuarryClientConfiguration {

	@Bean
	public QuarryApi quarryWebclientService(ObservationRegistry observationRegistry, QuarryClientProperties properties) {
		var webClient = WebClient.builder()
				.baseUrl(properties.baseUrl())
				.observationRegistry(observationRegistry)
				.defaultStatusHandler(HttpStatusCode::is4xxClientError, response -> switch (response.statusCode().value()) {
					case 404 -> response.bodyToMono(String.class)
							.defaultIfEmpty("unknown menhir")
							.map(UnknownMenhirException::new);
					default -> response.createException();
				})
				.build();
		var adapter = WebClientAdapter.create(webClient);
		var factory = HttpServiceProxyFactory.builderFor(adapter).build();
		return factory.createClient(QuarryApi.class);
	}

	@ConfigurationProperties(prefix = "obelix.quarry")
	public record QuarryClientProperties(String baseUrl) {}
}
