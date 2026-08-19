package dev.cyberjar.migrationdemo;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/fragments")
public class DataFragmentController {

    private final DataFragmentService service;
    private final ArchiveResponseHeaders responseHeaders;


    public DataFragmentController(DataFragmentService service, ArchiveResponseHeaders responseHeaders) {
        this.service = service;
        this.responseHeaders = responseHeaders;
    }

    @GetMapping
    public List<DataFragmentResponse> findAll() {
        return service.findAll()
                .stream()
                .map(DataFragmentResponse::from)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DataFragmentResponse> findById(
            @PathVariable Long id) {

        return service.findById(id)
                .map(fragment ->
                        new ResponseEntity<>(
                                DataFragmentResponse.from(fragment),
                                responseHeaders.forFragment(fragment),
                                HttpStatus.OK
                        )
                )
                .orElseGet(() ->
                        ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<DataFragmentResponse> create(
            @Valid @RequestBody CreateDataFragmentRequest request) {

        DataFragment created = service.create(
                request.label(),
                request.sourceNode(),
                request.accessFee(),
                request.capturedAt()
        );

        URI location =
                URI.create("/fragments/" + created.getId());

        return new ResponseEntity<>(
                DataFragmentResponse.from(created),
                responseHeaders.forCreatedFragment(
                        created,
                        location
                ),
                HttpStatus.CREATED
        );
    }
}
