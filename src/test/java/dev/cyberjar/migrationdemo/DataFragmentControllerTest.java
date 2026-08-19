package dev.cyberjar.migrationdemo;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;

@WebMvcTest(DataFragmentController.class)
@Import({
        JacksonConfig.class,
        ArchiveResponseHeaders.class
})
class DataFragmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DataFragmentService service;

    @Test
    void returnsFragmentAsJson() throws Exception {

        DataFragment fragment = new DataFragment(
                1L,
                "Transit Grid Snapshot",
                "Sector-7 Relay",
                new BigDecimal("24.90"),
                LocalDate.of(2084, 3, 17)
        );

        when(service.findById(1L))
                .thenReturn(Optional.of(fragment));

        mockMvc.perform(get("/fragments/1"))
                .andExpect(status().isOk())

                .andExpect(header().string(
                        "X-Archive-Source-Node",
                        "Sector-7 Relay"
                ))

                .andExpect(header().string(
                        "ETag",
                        "\"fragment-1\""
                ))

                .andExpect(header().string(
                        "Cache-Control",
                        "max-age=300, public"
                ))

                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.label")
                        .value("Transit Grid Snapshot"))
                .andExpect(jsonPath("$.sourceNode")
                        .value("Sector-7 Relay"))
                .andExpect(jsonPath("$.accessFee")
                        .value("24.90 cr"))
                .andExpect(jsonPath("$.capturedAt")
                        .value("2084-03-17"));
    }
}