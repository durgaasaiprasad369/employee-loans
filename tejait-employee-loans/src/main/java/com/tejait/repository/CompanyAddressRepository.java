package com.tejait.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tejait.model.CompanyAddress;

@Repository
public interface CompanyAddressRepository extends JpaRepository<CompanyAddress, Integer>{

	CompanyAddress findByAppId(int appId);
	Boolean existsByAppId(int appId);
	

}
