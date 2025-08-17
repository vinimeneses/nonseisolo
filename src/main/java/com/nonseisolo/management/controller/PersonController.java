package com.nonseisolo.management.controller;

import com.nonseisolo.management.model.Person;
import com.nonseisolo.management.repository.PersonRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/persons")
public class PersonController {

    private final PersonRepository repository;

    public PersonController(PersonRepository repository) {
        this.repository = repository;
    }


    @PostMapping
    public Person create(@RequestBody Person person) {
        return repository.save(person);
    }

    // READ ALL
    @GetMapping
    public List<Person> getAll() {
        return repository.findAll();
    }

    // READ by ID
    @GetMapping("/{id}")
    public Person getById(@PathVariable Long id) {
        return repository.findById(id).orElseThrow();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Person update(@PathVariable Long id, @RequestBody Person personDetails) {
        Person person = repository.findById(id).orElseThrow();
        person.setName(personDetails.getName());
        person.setAddress(personDetails.getAddress());
        person.setCitizenship(personDetails.getCitizenship());
        person.setContribution(personDetails.getContribution());
        person.setTaxCode(personDetails.getTaxCode());
        return repository.save(person);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
