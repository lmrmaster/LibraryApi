
package net.andrecarbajal.libraryapi.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import net.andrecarbajal.libraryapi.application.service.PublisherService;
import net.andrecarbajal.libraryapi.domain.publisher.Publisher;
import net.andrecarbajal.libraryapi.domain.publisher.PublisherRecord;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Publisher Controller")
@RestController
@RequestMapping("/api/v1/publisher")
@RequiredArgsConstructor
public class PublisherController {

    private final PublisherService publisherService;

    @PostMapping
    @Operation(summary = "Create a new publisher")
    public ResponseEntity<Publisher> createPublisher(
            @RequestBody PublisherRecord data) {

        return ResponseEntity.ok(
                publisherService.createPublisher(data));
    }

    @GetMapping
    @Operation(summary = "Get all publishers")
    public ResponseEntity<List<Publisher>> getPublishers() {
        return ResponseEntity.ok(
                publisherService.getPublishers());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a publisher by ID")
    public ResponseEntity<Publisher> getPublisher(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                publisherService.getPublisher(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a publisher by ID")
    public ResponseEntity<Publisher> updatePublisher(
            @PathVariable Long id,
            @RequestBody PublisherRecord data) {

        return ResponseEntity.ok(
                publisherService.updatePublisher(id, data));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a publisher by ID")
    public ResponseEntity<Void> deletePublisher(
            @PathVariable Long id) {

        publisherService.deletePublisher(id);

        return ResponseEntity.noContent().build();
    }
}

