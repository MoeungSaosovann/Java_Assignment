package org.assignment_group_1.backend_api.service;

import org.assignment_group_1.backend_api.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Transactional
public abstract class CrudService<E, Q, R> {
    private final JpaRepository<E, Integer> repository;
    private final String resource;

    protected CrudService(JpaRepository<E, Integer> repository, String resource) {
        this.repository = repository;
        this.resource = resource;
    }

    protected abstract E newEntity();
    protected abstract void apply(E entity, Q request);
    protected abstract R toResponse(E entity);

    protected E require(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException(resource, id));
    }

    public R create(Q request) {
        E entity = newEntity();
        apply(entity, request);
        return toResponse(repository.save(entity));
    }

    public R update(Integer id, Q request) {
        E entity = require(id);
        apply(entity, request);
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public R getDataById(Integer id) {
        return toResponse(require(id));
    }

    @Transactional(readOnly = true)
    public List<R> getAllData() {
        return repository.findAll(Sort.by("id")).stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public Page<R> getDataPagination(int page, int size) {
        return repository.findAll(PageRequest.of(page, size, Sort.by("id"))).map(this::toResponse);
    }

    public void delete(Integer id) {
        repository.delete(require(id));
    }
}
