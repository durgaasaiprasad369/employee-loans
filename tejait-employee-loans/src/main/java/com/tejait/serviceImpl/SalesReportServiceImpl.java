package com.tejait.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tejait.model.SalesReport;
import com.tejait.service.SalesReportRepository;
import com.tejait.service.SalesReportService;
@Service
public class SalesReportServiceImpl implements SalesReportService{

	@Autowired
	SalesReportRepository salesRepository;
	@Override
	public List<SalesReport> saveReportList(List<SalesReport> salesList) {
		return salesRepository.saveAll(salesList);
	}
	
	@Override
	public List<SalesReport> findAllSalesReport(Integer appId) {
		return salesRepository.findByAppid(appId);
	}

}
