package com.tejait.service;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tejait.model.PersonDetails;
import com.tejait.model.SalesReport;

@Repository
public interface SalesReportRepository extends JpaRepository<SalesReport, Integer> {
	List<SalesReport> findByAppid(int appid);
}
