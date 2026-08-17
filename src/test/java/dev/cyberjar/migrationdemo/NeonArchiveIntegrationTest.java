package dev.cyberjar.migrationdemo;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(
        webEnvironment =
                SpringBootTest.WebEnvironment.RANDOM_PORT
)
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

        assertThat(created.getHeaders().getLocation())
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
    }
}
