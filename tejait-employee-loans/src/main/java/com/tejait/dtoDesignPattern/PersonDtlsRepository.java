package com.tejait.dtoDesignPattern;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonDtlsRepository extends JpaRepository<PersonDtls, Integer>{	
}
