package com.nonseisolo.management.service;

import com.nonseisolo.management.dto.PersonRequestDTO;
import com.nonseisolo.management.dto.PersonResponseDTO;

import java.util.List;

public interface PersonService {
    List<PersonResponseDTO> findAll();

    PersonResponseDTO findById(Long id);

    PersonResponseDTO create(PersonRequestDTO personDTO);

    PersonResponseDTO update(Long id, PersonRequestDTO personDTO);

    void delete(Long id);
}
