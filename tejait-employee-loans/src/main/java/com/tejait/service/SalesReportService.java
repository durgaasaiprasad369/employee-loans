package com.tejait.service;

import java.util.List;

import com.tejait.model.SalesReport;

public interface SalesReportService {

	List<SalesReport> saveReportList(List<SalesReport> salesList);

	List<SalesReport> findAllSalesReport(Integer appId);

}
