package com.tejait.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tejait.model.PersonDetails;


public interface PersonService {
 public List<PersonDetails> savePersonDetails(List<PersonDetails> personsList);

public List<PersonDetails> getPersonsDeatils(int appId);
}
