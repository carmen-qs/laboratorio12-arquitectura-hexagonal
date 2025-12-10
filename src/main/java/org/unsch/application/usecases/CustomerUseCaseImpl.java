package org.unsch.application.usecases;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.unsch.application.mappers.CustomerMapper;
import org.unsch.domain.ports.in.CustomerUseCase;
import org.unsch.domain.ports.out.CustomerPort;
import org.unsch.dtos.CustomerDTO;
import org.unsch.models.Customer;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class CustomerUseCaseImpl implements CustomerUseCase {

    private final CustomerPort customerPort;
    private final CustomerMapper mapper;

    public CustomerUseCaseImpl(CustomerPort customerPort, CustomerMapper mapper) {
        this.customerPort = customerPort;
        this.mapper = mapper;
    }

    @Override
    public CustomerDTO createCustomer(CustomerDTO dto) {
        // Validación
        if (dto.getName() == null || dto.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es requerido");
        }
        if (dto.getDni() == null || !dto.getDni().matches("\\d{8}")) {
            throw new IllegalArgumentException("DNI debe tener 8 dígitos");
        }
        if (dto.getEmail() == null || !dto.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("Email inválido");
        }

        // Verificar duplicados
        if (customerPort.findByDni(dto.getDni()).isPresent()) {
            throw new IllegalArgumentException("Ya existe cliente con DNI: " + dto.getDni());
        }
        if (customerPort.findByEmail(dto.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Ya existe cliente con email: " + dto.getEmail());
        }

        Customer entity = mapper.toEntity(dto);
        Customer saved = customerPort.save(entity);
        return mapper.toDTO(saved);
    }

    @Override
    public Optional<CustomerDTO> findCustomerById(Long id) {
        return customerPort.findById(id).map(mapper::toDTO);
    }

    @Override
    public Optional<CustomerDTO> findCustomerByDni(String dni) {
        return customerPort.findByDni(dni).map(mapper::toDTO);
    }

    @Override
    public Optional<CustomerDTO> findCustomerByEmail(String email) {
        return customerPort.findByEmail(email).map(mapper::toDTO);
    }

    @Override
    public List<CustomerDTO> findAllCustomers() {
        return customerPort.findAll().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CustomerDTO updateCustomer(Long id, CustomerDTO dto) {
        Customer existing = customerPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));

        existing.setName(dto.getName());
        existing.setDni(dto.getDni());
        existing.setEmail(dto.getEmail());

        Customer updated = customerPort.save(existing);
        return mapper.toDTO(updated);
    }

    @Override
    public void deleteCustomer(Long id) {
        if (!customerPort.existsById(id)) {
            throw new IllegalArgumentException("Cliente no encontrado");
        }
        customerPort.deleteById(id);
    }
}