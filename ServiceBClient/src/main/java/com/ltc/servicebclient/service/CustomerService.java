package com.ltc.servicebclient.service;

import com.ltc.servicebclient.dto.CustomerRequestDto;
import com.ltc.servicebclient.dto.CustomerResponseDto;
import com.ltc.servicebclient.mapper.CustomerMapper;
import com.ltc.servicebclient.model.CustomerEntity;
import com.ltc.servicebclient.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;
    private final CustomerMapper mapper;

    public List<CustomerResponseDto> findAll() {
        return mapper.toResponseList(repository.findAll());
    }

    public CustomerResponseDto findById(Long id) {
        CustomerEntity entity = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found with id: " + id));
        return mapper.toResponse(entity);
    }

    public CustomerResponseDto create(CustomerRequestDto dto) {
        CustomerEntity entity = mapper.toEntity(dto);
        return mapper.toResponse(repository.save(entity));
    }

    public CustomerResponseDto update(Long id, CustomerRequestDto dto) {
        CustomerEntity entity = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found with id: " + id));
        mapper.updateEntity(dto, entity);
        return mapper.toResponse(repository.save(entity));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
