package com.tejait.serviceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tejait.model.PersonDetails;
import com.tejait.repository.PersonRepository;
import com.tejait.service.PersonService;

import jakarta.persistence.*;
import jakarta.transaction.Transactional;
@Service
public class PersonServiceImpl implements PersonService{

	@Autowired
	PersonRepository repository;
	
	@Override
	@Transactional
	public List<PersonDetails> savePersonDetails(List<PersonDetails> list) {
      return repository.saveAll(list);
	}



	@Override
	public List<PersonDetails> getPersonsDeatils(int appId) {
		return repository.findByAppid(appId);
	}

}
