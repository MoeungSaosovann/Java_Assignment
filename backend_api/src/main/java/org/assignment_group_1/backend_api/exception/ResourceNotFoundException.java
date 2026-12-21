package org.assignment_group_1.backend_api.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String resource, Integer id) {
        super(resource + " with id " + id + " was not found");
    }
}
