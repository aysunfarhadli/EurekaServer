package com.ltc.serviceaclient.service;

import com.ltc.serviceaclient.dto.EstateRequestDto;
import com.ltc.serviceaclient.dto.EstateResponseDto;
import com.ltc.serviceaclient.mapper.EstateMapper;
import com.ltc.serviceaclient.model.EstateEntity;
import com.ltc.serviceaclient.repository.EstateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstateService {

    private final EstateRepository repository;
    private final EstateMapper mapper;

    public List<EstateResponseDto> findAll() {
        return mapper.toResponseList(repository.findAll());
    }

    public EstateResponseDto findById(Long id) {
        EstateEntity entity = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Estate not found with id: " + id));
        return mapper.toResponse(entity);
    }

    public EstateResponseDto create(EstateRequestDto dto) {
        EstateEntity entity = mapper.toEntity(dto);
        return mapper.toResponse(repository.save(entity));
    }

    public EstateResponseDto update(Long id, EstateRequestDto dto) {
        EstateEntity entity = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Estate not found with id: " + id));
        mapper.updateEntity(dto, entity);
        return mapper.toResponse(repository.save(entity));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
