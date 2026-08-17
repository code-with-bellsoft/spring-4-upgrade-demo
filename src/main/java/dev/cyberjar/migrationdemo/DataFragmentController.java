package dev.cyberjar.migrationdemo;

import jakarta.validation.Valid;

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

    public DataFragmentController(DataFragmentService service) {
        this.service = service;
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
                .map(DataFragmentResponse::from)
                .map(ResponseEntity::ok)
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

        return ResponseEntity
                .created(location)
                .body(DataFragmentResponse.from(created));
    }
}
