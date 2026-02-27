package com.gestion.clientes.repository;

import com.gestion.clientes.model.Cliente;

import java.util.List;

public abstract class ClienteRepositoryImpl implements ClienteRepository {
    @Override
    public void flush() {

    }

    @Override
    public <S extends Cliente> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends Cliente> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<Cliente> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public Cliente getOne(Long aLong) {
        return null;
    }

    @Override
    public Cliente getById(Long aLong) {
        return null;
    }

    @Override
    public Cliente getReferenceById(Long aLong) {
        return null;
    }

    @Override
    public <S extends Cliente> List<S> findAll(org.springframework.data.domain.Example<S> example, org.springframework.data.domain.Sort sort) {
        return List.of();
    }

    @Override
    public <S extends Cliente> List<S> findAll(org.springframework.data.domain.Example<S> example) {
        return List.of();
    }
}
