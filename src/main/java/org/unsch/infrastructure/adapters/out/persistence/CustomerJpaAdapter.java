package org.unsch.infrastructure.adapters.out.persistence;

import org.springframework.stereotype.Repository;
import org.unsch.domain.ports.out.CustomerPort;
import org.unsch.models.Customer;
import org.unsch.repositories.CustomerRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Repository
public class CustomerJpaAdapter implements CustomerPort {

    private final CustomerRepository jpaRepository;

    public CustomerJpaAdapter(CustomerRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Customer save(Customer customer) {
        return jpaRepository.save(customer);
    }

    @Override
    public Optional<Customer> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<Customer> findByDni(String dni) {
        return jpaRepository.findByDni(dni);
    }

    @Override
    public Optional<Customer> findByEmail(String email) {
        return jpaRepository.findByEmail(email);
    }

    @Override
    public List<Customer> findAll() {
        return StreamSupport.stream(jpaRepository.findAll().spliterator(), false)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }
}