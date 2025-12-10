package org.unsch.domain.ports.out;

import org.unsch.models.Customer;
import java.util.List;
import java.util.Optional;

public interface CustomerPort {
    Customer save(Customer customer);

    Optional<Customer> findById(Long id);

    Optional<Customer> findByDni(String dni);

    Optional<Customer> findByEmail(String email);

    List<Customer> findAll();

    void deleteById(Long id);

    boolean existsById(Long id);
}