package com.nonseisolo.management.service.impl;

import com.nonseisolo.management.dto.PersonRequestDTO;
import com.nonseisolo.management.dto.PersonResponseDTO;
import com.nonseisolo.management.exception.ResourceNotFoundException;
import com.nonseisolo.management.model.Person;
import com.nonseisolo.management.repository.PersonRepository;
import com.nonseisolo.management.service.PersonService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    public PersonServiceImpl(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public List<PersonResponseDTO> findAll() {
        return personRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PersonResponseDTO findById(Long id) {
        return personRepository.findById(id)
                .map(this::toResponseDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Person not found with ID: " + id));
    }

    @Override
    public PersonResponseDTO create(PersonRequestDTO personDTO) {
        Person person = toEntity(personDTO);
        Person savedPerson = personRepository.save(person);
        return toResponseDTO(savedPerson);
    }

    @Override
    public PersonResponseDTO update(Long id, PersonRequestDTO personDTO) {
        return personRepository.findById(id).map(person -> {
            person.setName(personDTO.getName());
            person.setSurname(personDTO.getSurname());
            person.setBirthday(personDTO.getBirthday());
            person.setCitizenship(personDTO.getCitizenship());
            person.setTaxCode(personDTO.getTaxCode());
            person.setPhoneNumber(personDTO.getPhoneNumber());
            person.setAddress(personDTO.getAddress());
            person.setContribution(personDTO.getContribution());
            Person updatedPerson = personRepository.save(person);
            return toResponseDTO(updatedPerson);
        }).orElseThrow(() -> new ResourceNotFoundException("Person not found with ID: " + id));
    }

    @Override
    public void delete(Long id) {
        if (!personRepository.existsById(id)) {
            throw new ResourceNotFoundException("Person not found with ID: " + id);
        }
        personRepository.deleteById(id);
    }

    // Utility conversion methods
    private PersonResponseDTO toResponseDTO(Person person) {
        PersonResponseDTO dto = new PersonResponseDTO();
        dto.setId(person.getId());
        dto.setName(person.getName());
        dto.setSurname(person.getSurname());
        dto.setBirthday(person.getBirthday());
        dto.setCitizenship(person.getCitizenship());
        dto.setTaxCode(person.getTaxCode());
        dto.setPhoneNumber(person.getPhoneNumber());
        dto.setAddress(person.getAddress());
        dto.setContribution(person.getContribution());
        return dto;
    }

    private Person toEntity(PersonRequestDTO dto) {
        Person person = new Person();
        person.setName(dto.getName());
        person.setSurname(dto.getSurname());
        person.setBirthday(dto.getBirthday());
        person.setCitizenship(dto.getCitizenship());
        person.setTaxCode(dto.getTaxCode());
        person.setPhoneNumber(dto.getPhoneNumber());
        person.setAddress(dto.getAddress());
        person.setContribution(dto.getContribution());
        return person;
    }
}