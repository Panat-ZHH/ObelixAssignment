package ch.bbw.obelix.quarry;

import ch.bbw.obelix.quarry.api.dto.MenhirDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.reactive.server.WebTestClient;

@AutoConfigureWebTestClient
@ActiveProfiles("test")
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class ObelixQuarryApplicationTests {

	@Autowired
	private WebTestClient webTestClient;

	@Test
	void listsAndDeletesMenhirs() {
		var menhirs = webTestClient.get()
				.uri("/api/menhirs")
				.exchange()
				.expectStatus().isOk()
				.expectBodyList(MenhirDto.class)
				.returnResult()
				.getResponseBody();

		var anyId = menhirs.getFirst().id();

		webTestClient.get().uri("/api/menhirs/{id}", anyId).exchange().expectStatus().isOk();
		webTestClient.delete().uri("/api/quarry/{id}", anyId).exchange().expectStatus().isOk();
		webTestClient.get().uri("/api/menhirs/{id}", anyId).exchange().expectStatus().isNotFound();
	}
}
