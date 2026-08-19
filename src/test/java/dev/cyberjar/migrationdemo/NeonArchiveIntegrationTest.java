package dev.cyberjar.migrationdemo;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(
        webEnvironment =
                SpringBootTest.WebEnvironment.RANDOM_PORT
)
@AutoConfigureTestRestTemplate
class NeonArchiveIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void storesAndRetrievesFragment() {

        String requestBody = """
            {
              "label": "Orbital Weather Feed",
              "sourceNode": "Aster Relay",
              "accessFee": 31.5,
              "capturedAt": "2084-04-02"
            }
            """;

        // Request headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> request =
                new HttpEntity<>(requestBody, headers);

        ResponseEntity<String> created =
                restTemplate.postForEntity(
                        "/fragments",
                        request,
                        String.class
                );

        assertThat(created.getStatusCode().value())
                .isEqualTo(201);

        assertThat(created.getBody())
                .contains(
                        "\"label\":\"Orbital Weather Feed\"",
                        "\"accessFee\":\"31.50 cr\""
                );

        // Response headers returned after creation
        assertThat(created.getHeaders().getLocation())
                .isNotNull();

        assertThat(
                created.getHeaders()
                        .getFirst("X-Archive-Source-Node")
        )
                .isEqualTo("Aster Relay");

        assertThat(created.getHeaders().getETag())
                .isNotNull();

        String location =
                created.getHeaders()
                        .getLocation()
                        .toString();

        ResponseEntity<String> retrieved =
                restTemplate.getForEntity(
                        location,
                        String.class
                );

        assertThat(retrieved.getStatusCode().value())
                .isEqualTo(200);

        assertThat(retrieved.getBody())
                .contains(
                        "\"label\":\"Orbital Weather Feed\"",
                        "\"sourceNode\":\"Aster Relay\"",
                        "\"accessFee\":\"31.50 cr\"",
                        "\"capturedAt\":\"2084-04-02\""
                );

        // Response headers returned when retrieving the fragment
        assertThat(
                retrieved.getHeaders()
                        .getFirst("X-Archive-Source-Node")
        )
                .isEqualTo("Aster Relay");

        assertThat(retrieved.getHeaders().getETag())
                .isNotNull();

        String cacheControl =
                retrieved.getHeaders()
                        .getFirst(HttpHeaders.CACHE_CONTROL);

        assertThat(cacheControl)
                .contains("max-age=300")
                .contains("public");
    }

}
