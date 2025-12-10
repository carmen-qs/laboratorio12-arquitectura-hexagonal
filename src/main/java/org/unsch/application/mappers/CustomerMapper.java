package org.unsch.application.mappers;

import org.springframework.stereotype.Component;
import org.unsch.dtos.CustomerDTO;
import org.unsch.models.Customer;

@Component
public class CustomerMapper {

    public CustomerDTO toDTO(Customer entity) {
        if (entity == null)
            return null;

        CustomerDTO dto = new CustomerDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setDni(entity.getDni());
        dto.setEmail(entity.getEmail());
        return dto;
    }

    public Customer toEntity(CustomerDTO dto) {
        if (dto == null)
            return null;

        Customer entity = new Customer();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setDni(dto.getDni());
        entity.setEmail(dto.getEmail());
        return entity;
    }
}