
package net.andrecarbajal.libraryapi.application.service;

import lombok.RequiredArgsConstructor;
import net.andrecarbajal.libraryapi.domain.author.Author;
import net.andrecarbajal.libraryapi.domain.author.AuthorRecord;
import net.andrecarbajal.libraryapi.domain.author.AuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;

    @Transactional
    public Author createAuthor(AuthorRecord data) {
        Author author = Author.builder()
                .name(data.name())
                .lastName(data.lastName())
                .build();

        return authorRepository.save(author);
    }

    @Transactional(readOnly = true)
    public List<Author> getAuthors() {
        return authorRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Author> getAuthor(Long id) {
        return authorRepository.findById(id);
    }

    @Transactional
    public Optional<Author> updateAuthor(Long id, AuthorRecord data) {
        return authorRepository.findById(id)
                .map(author -> {
                    author.setName(data.name());
                    author.setLastName(data.lastName());
                    return authorRepository.save(author);
                });
    }

    @Transactional
    public boolean deleteAuthor(Long id) {
        return authorRepository.findById(id)
                .map(author -> {
                    authorRepository.delete(author);
                    return true;
                })
                .orElse(false);
    }
}

