package com.nonseisolo.management.service.test;

import com.nonseisolo.management.dto.PersonRequestDTO;
import com.nonseisolo.management.dto.PersonResponseDTO;
import com.nonseisolo.management.exception.ResourceNotFoundException;
import com.nonseisolo.management.model.Person;
import com.nonseisolo.management.repository.PersonRepository;
import com.nonseisolo.management.service.impl.PersonServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PersonServiceTest {

    @Mock
    private PersonRepository personRepository;

    @InjectMocks
    private PersonServiceImpl personService;

    private Person person;
    private PersonRequestDTO personRequestDTO;

    @BeforeEach
    void setUp() {
        person = new Person();
        person.setId(1L);
        person.setName("Joe");
        person.setSurname("Doe");
        person.setBirthday(LocalDate.of(1990, 5, 15));
        person.setCitizenship("American");
        person.setTaxCode("JD12345678");
        person.setPhoneNumber("555-1234");
        person.setAddress("123 Main Street");
        person.setContribution(50.75f);

        personRequestDTO = new PersonRequestDTO();
        personRequestDTO.setName("Joe");
        personRequestDTO.setSurname("Doe");
        personRequestDTO.setBirthday(LocalDate.of(1990, 5, 15));
        personRequestDTO.setCitizenship("American");
        personRequestDTO.setTaxCode("JD12345678");
        personRequestDTO.setPhoneNumber("555-1234");
        personRequestDTO.setAddress("123 Main Street");
        personRequestDTO.setContribution(50.75f);
    }

    // --- Testes para findById ---
    @Test
    void shouldFindPersonByIdWhenPersonExists() {
        when(personRepository.findById(1L)).thenReturn(Optional.of(person));

        PersonResponseDTO foundPerson = personService.findById(1L);

        assertNotNull(foundPerson);
        assertEquals(1L, foundPerson.getId());
        assertEquals("Joe", foundPerson.getName());
        verify(personRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenPersonDoesNotExist() {
        when(personRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> personService.findById(2L));
        verify(personRepository, times(1)).findById(2L);
    }

    // --- Teste para findAll ---
    @Test
    void shouldFindAllPersons() {
        List<Person> personList = Collections.singletonList(person);
        when(personRepository.findAll()).thenReturn(personList);

        List<PersonResponseDTO> foundPersons = personService.findAll();

        assertNotNull(foundPersons);
        assertFalse(foundPersons.isEmpty());
        assertEquals(1, foundPersons.size());
        verify(personRepository, times(1)).findAll();
    }

    // --- Testes para create ---
    @Test
    void shouldCreateNewPersonSuccessfully() {
        when(personRepository.save(any(Person.class))).thenReturn(person);

        PersonResponseDTO createdPerson = personService.create(personRequestDTO);

        assertNotNull(createdPerson);
        assertEquals(1L, createdPerson.getId());
        assertEquals("Joe", createdPerson.getName());
        verify(personRepository, times(1)).save(any(Person.class));
    }

    // --- Testes para update ---
    @Test
    void shouldUpdateExistingPersonSuccessfully() {
        Person updatedPerson = new Person();
        updatedPerson.setId(1L);
        updatedPerson.setName("Jane");
        updatedPerson.setSurname("Doe");

        PersonRequestDTO updatedPersonDTO = new PersonRequestDTO();
        updatedPersonDTO.setName("Jane");
        updatedPersonDTO.setSurname("Doe");
        updatedPersonDTO.setBirthday(LocalDate.of(1990, 5, 15));

        when(personRepository.findById(1L)).thenReturn(Optional.of(person));
        when(personRepository.save(any(Person.class))).thenReturn(updatedPerson);

        PersonResponseDTO result = personService.update(1L, updatedPersonDTO);

        assertNotNull(result);
        assertEquals("Jane", result.getName());
        verify(personRepository, times(1)).findById(1L);
        verify(personRepository, times(1)).save(any(Person.class));
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistentPerson() {
        when(personRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> personService.update(2L, personRequestDTO));
        verify(personRepository, times(1)).findById(2L);
        verify(personRepository, never()).save(any(Person.class));
    }

    // --- Testes para delete ---
    @Test
    void shouldDeletePersonSuccessfully() {
        when(personRepository.existsById(1L)).thenReturn(true);
        doNothing().when(personRepository).deleteById(1L);

        personService.delete(1L);

        verify(personRepository, times(1)).existsById(1L);
        verify(personRepository, times(1)).deleteById(1L);
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistentPerson() {
        when(personRepository.existsById(2L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> personService.delete(2L));
        verify(personRepository, times(1)).existsById(2L);
        verify(personRepository, never()).deleteById(anyLong());
    }
}