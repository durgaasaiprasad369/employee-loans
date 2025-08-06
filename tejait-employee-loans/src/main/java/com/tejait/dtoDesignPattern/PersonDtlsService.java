package com.tejait.dtoDesignPattern;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PersonDtlsService {

	@Autowired
	PersonDtlsRepository repository;
	public PersonDtls savePersonDtls(PersonDtls personDtls) {
		return repository.save(personDtls);
	}

	public List<PersonCardDtlsDTO> findAllData(){
		List<PersonDtls> list=repository.findAll(); // 5 entity objects  1.manoj, 2.sairam, 3.vamsi
		                                          // sairam, manoj- entity(DTO)
		return list.stream().map(PersonDtlsService:: convertEntityToDto).collect(Collectors.toList());
	}
	// convertEntityToDTO
	public static PersonCardDtlsDTO convertEntityToDto(PersonDtls personDtls) {// entity Manoj, sairam
		PersonCardDtlsDTO dto=new  PersonCardDtlsDTO();
		dto.setName(personDtls.getName());
		dto.setAge(personDtls.getAge());
		dto.setHolder(personDtls.getCardDtls().getHolder());
		dto.setCardnum(personDtls.getCardDtls().getCardnum());
		return dto;// manoj, sariam dto
	}
}
