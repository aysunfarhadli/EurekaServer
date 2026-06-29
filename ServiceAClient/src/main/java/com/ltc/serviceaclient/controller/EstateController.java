package com.ltc.serviceaclient.controller;

import com.ltc.serviceaclient.dto.EstateRequestDto;
import com.ltc.serviceaclient.dto.EstateResponseDto;
import com.ltc.serviceaclient.service.EstateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estates")
@RequiredArgsConstructor
@Tag(name = "Estate", description = "Real estate management API")
public class EstateController {

    private final EstateService service;

    @GetMapping
    @Operation(summary = "Get all estates")
    public List<EstateResponseDto> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get estate by id")
    public EstateResponseDto getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @Operation(summary = "Create a new estate")
    public ResponseEntity<EstateResponseDto> create(@RequestBody EstateRequestDto dto) {
        return new ResponseEntity<>(service.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing estate")
    public EstateResponseDto update(@PathVariable Long id, @RequestBody EstateRequestDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an estate")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
