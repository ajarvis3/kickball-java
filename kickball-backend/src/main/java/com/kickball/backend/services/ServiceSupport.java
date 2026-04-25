package com.kickball.backend.services;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

final class ServiceSupport {

    private ServiceSupport() {
    }

    static <T> T requireEntity(JpaRepository<T, Long> repository, Long id, String resourceName) {
        if (id == null) {
            throw new ResponseStatusException(BAD_REQUEST, resourceName + " id is required");
        }

        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, resourceName + " " + id + " not found"));
    }
}
