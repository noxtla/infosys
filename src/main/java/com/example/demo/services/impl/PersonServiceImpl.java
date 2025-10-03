package com.example.demo.services.impl;

import com.example.demo.models.Person;
import com.example.demo.repositories.IPersonRepository;
import com.example.demo.services.interfaces.IPersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonServiceImpl implements IPersonService {

    @Autowired
    private IPersonRepository personRepository;

    @Override
    public List<Person> listAll() {
        return personRepository.findAll();
    }
}
