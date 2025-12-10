package org.unsch.domain.ports.in;

import org.unsch.dtos.CustomerDTO;
import java.util.List;
import java.util.Optional;

public interface CustomerUseCase {
    CustomerDTO createCustomer(CustomerDTO dto);

    Optional<CustomerDTO> findCustomerById(Long id);

    Optional<CustomerDTO> findCustomerByDni(String dni);

    Optional<CustomerDTO> findCustomerByEmail(String email);

    List<CustomerDTO> findAllCustomers();

    CustomerDTO updateCustomer(Long id, CustomerDTO dto);

    void deleteCustomer(Long id);
}