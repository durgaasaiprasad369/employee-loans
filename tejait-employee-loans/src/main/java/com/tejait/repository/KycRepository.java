package com.tejait.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tejait.model.LoanKyc;

public interface KycRepository extends JpaRepository<LoanKyc, Integer>{

	public LoanKyc findByAppid(Integer id);
}
