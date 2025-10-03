package com.example.demo.services.impl;

import com.example.demo.models.PersonDTO;
import com.example.demo.repositories.IPersonRepository;
import com.example.demo.services.interfaces.IPersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonServiceImpl implements IPersonService {

    private final IPersonRepository personRepository;

    @Autowired
    public PersonServiceImpl(IPersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public List<PersonDTO> getAllPeople() {
        return personRepository.findAll();
    }

    @Override
    public Optional<PersonDTO> getPersonById(Long id) {
        return personRepository.findById(id);
    }
}
