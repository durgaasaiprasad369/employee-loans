package com.tejait.serviceImpl;

import java.util.ArrayList;
import java.util.List;


import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.tejait.builderdesignpattern.ApiResponse;
import com.tejait.builderdesignpattern.ResponseBuilder;
import com.tejait.model.Employee;
import com.tejait.repository.EmployeeRepository;
import com.tejait.service.EmployeeService;
import com.tejait.util.SearchFilters;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	
    @Autowired
	EmployeeRepository empRepository;
	
	@Override
	public Employee saveEmployee(Employee emp) {
	// business logic (fname & lastname) = fullname
		String firstname=emp.getFname();// pavan
		String lastname=emp.getLname();// oggu
		String fullname=firstname.concat(" "+lastname);// pavan oggu
		emp.setFullname(fullname);
		// logic over
		Employee employee=empRepository.save(emp);// save, after that returns saved Object 
	    return   employee;
	}
    
	@Override
	public void deleteEmployeeById(Integer id) {
		empRepository.deleteById(id);
		
	}
	
	@Override
	public List<Employee> getAllEmployees(){
		//List<Employee> list=empRepository.findAll();
		List<Employee> list=empRepository.getAllEmployees();
		return list;
	}
	
	@Override
	public List<Employee> getbyfname(String fname){
		//return empRepository.findByFname(fname);
	return	empRepository.findByFirstName(fname);
	}
	@Override
	public List<Employee> findByDepartment(String dept) {
		List<Employee> list=empRepository.findByDept(dept);
		//List<Employee> list=empRepository.departmentEquals(dept);
		return list;
	}

	@Override
	public List<Employee> findByFnameAndLname(String fname, String lname) {
		return empRepository.findByFnameAndLname(fname, lname);
		//return empRepository.fnameAndLame(lname, fname);
	}

	@Override
	public List<Employee> findByAgeBetween(Integer age1, Integer age2) {
		return empRepository.findByAgeBetween(age1, age2);
		//return empRepository.ageBetween(age1, age2);
	}

	@Override
	public List<Employee> findBySalaryLessThan(Long salary) {
		return empRepository.findBySalaryLessThan(salary);
	}

	@Override
	public List<Employee> fnameLike(String fname) {
		return empRepository.findByFnameLike(fname);
	}

	@Override
	public List<Employee> findByFnameConatining(String fname) {
		return empRepository.findByFnameContaining(fname);
	}

	@Override
	public List<Employee> findByAgeOrderByDesc(Integer age) {
		return empRepository.findByAgeOrderByFnameDesc(age);
	}

	@Override
	public List<Employee> findByDeptIn(List<String> depts) {
		return empRepository.findByDeptIn(depts);
	}

	@Override
	public Page<Employee> getPagination(Integer pageNum,Integer recordSize){
		Pageable pageable=PageRequest.of(pageNum, recordSize);// 0, 1-5
		Page<Employee> page=empRepository.findAll(pageable);
		return page;
	}
	
	
	
	@Override
	public List<Employee> serachFiltersData(String filterType, String empCode){
	   List<Employee> list=new  ArrayList<Employee>();// empty list        
		SearchFilters serachType=SearchFilters.valueOf(filterType);// startsWith
		switch (serachType) {// startswith
		case startWith: // true
			list=empRepository.findByEmpCodeStartingWith(empCode);// ja- 2rec
			break;	
		case endsWith:
			list=empRepository.findByEmpCodeEndingWith(empCode);
			break;
		case contains:
			list=empRepository.findByEmpCodeContaining(empCode);
			break;
		case notContains:
			list=empRepository.findByEmpCodeNotContaining(empCode);
			break;
		case equals:
			list=empRepository.findByEmpCodeEquals(empCode);
			break;
		case notEquals:
			list=empRepository.findByEmpCodeNot(empCode);
			break;
		}
		return list;// emptylist	
	}
	
	@Override
	public List<Employee> searchEmployees(String input){
	return	empRepository.searchData(input);
	}
	//http://localhost:8080/employee/dataSorting?property=fname&orderType=DESC
		@Override
		public List<Employee> findAllEmpsSorting(String property,String orderType) {
			if(orderType.equalsIgnoreCase("DESC")) {
				return empRepository.findAll(Sort.by(Sort.Direction.DESC,property));
			}
			    return empRepository.findAll(Sort.by(Sort.Direction.ASC,property));
		}
	@Override
	public boolean existById(Integer id) {
		return empRepository.existsById(id);
	}
	
	
	@Autowired
	ResponseBuilder builder;
	
	@Override
	public ResponseEntity<ApiResponse> buildeResponse(HttpHeaders headers){
		List<Employee> listBody=empRepository.findAll();
return builder.buildResponse(headers, 200, "fetching All Employees Data", listBody);
	}
}

