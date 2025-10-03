package com.example.demo.services.interfaces;

import com.example.demo.models.PersonDTO;

import java.util.List;
import java.util.Optional;

public interface IPersonService {
    List<PersonDTO> getAllPeople();
    Optional<PersonDTO> getPersonById(Long id);
}
