package com.example.librarymanagement.service;

import com.example.librarymanagement.dto.AuthorDTO;
import com.example.librarymanagement.entity.Author;
import com.example.librarymanagement.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthorService {
    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public List<AuthorDTO> getAllAuthors() {
        return authorRepository.findAll().stream()
                .map(author -> new AuthorDTO(author.getId(), author.getName(), author.getBiography()))
                .collect(Collectors.toList());
    }

    public AuthorDTO getAuthorById(Long id) {
        return authorRepository.findById(id)
                .map(author -> new AuthorDTO(author.getId(), author.getName(), author.getBiography()))
                .orElseThrow(() -> new RuntimeException("Author not found"));
    }

    public AuthorDTO createAuthor(AuthorDTO dto) {
        Author author = Author.builder()
                .name(dto.getName())
                .biography(dto.getBiography())
                .build();
        Author saved = authorRepository.save(author);
        return new AuthorDTO(saved.getId(), saved.getName(), saved.getBiography());
    }

    public AuthorDTO updateAuthor(Long id, AuthorDTO dto) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        author.setName(dto.getName());
        author.setBiography(dto.getBiography());
        Author updated = authorRepository.save(author);
        return new AuthorDTO(updated.getId(), updated.getName(), updated.getBiography());
    }

    public void deleteAuthor(Long id) {
        authorRepository.deleteById(id);
    }
}
