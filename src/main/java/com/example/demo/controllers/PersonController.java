package com.example.demo.controllers;

import com.example.demo.models.Person;
import com.example.demo.services.interfaces.IPersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

    @Autowired
    private IPersonService personService;

    @GetMapping
    public List<Person> getAllPersons() {
        return personService.listAll();
    }
}
