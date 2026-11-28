
package net.andrecarbajal.libraryapi.application.service;

import lombok.RequiredArgsConstructor;
import net.andrecarbajal.libraryapi.domain.publisher.Publisher;
import net.andrecarbajal.libraryapi.domain.publisher.PublisherRecord;
import net.andrecarbajal.libraryapi.domain.publisher.PublisherRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PublisherService {

    private final PublisherRepository publisherRepository;

    @Transactional
    public Publisher createPublisher(PublisherRecord data) {
        Publisher publisher = Publisher.builder()
                .name(data.name())
                .build();

        return publisherRepository.save(publisher);
    }

    @Transactional(readOnly = true)
    public List<Publisher> getPublishers() {
        return publisherRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Publisher getPublisher(Long id) {
        return publisherRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Publisher not found"));
    }

    @Transactional
    public Publisher updatePublisher(Long id, PublisherRecord data) {
        Publisher publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Publisher not found"));

        publisher.setName(data.name());

        return publisherRepository.save(publisher);
    }

    @Transactional
    public void deletePublisher(Long id) {
        Publisher publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Publisher not found"));

        publisherRepository.delete(publisher);
    }
}

