package com.tejait.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tejait.model.LoanApplication;

@Repository
public interface LoanAppRepository extends JpaRepository<LoanApplication, Integer>{

	public boolean existsByMobile(long mobile);
	public boolean existsByMailId(String mail);
}
