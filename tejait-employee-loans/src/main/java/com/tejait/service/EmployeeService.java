package com.tejait.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;

import com.tejait.builderdesignpattern.ApiResponse;
import com.tejait.model.Employee;

public interface EmployeeService {

public	Employee saveEmployee(Employee emp);
public void deleteEmployeeById(Integer id);
public List<Employee> getAllEmployees();
public List<Employee> getbyfname(String fname);
public List<Employee> serachFiltersData(String filterType, String empCode);
public Page<Employee> getPagination(Integer pageNum, Integer recordSize);
public List<Employee> searchEmployees(String input);
public boolean existById(Integer id);
public ResponseEntity<ApiResponse> buildeResponse(HttpHeaders headers);
public List<Employee> findAllEmpsSorting(String property, String orderType);



List<Employee> findByDepartment(String dept);

List<Employee> findByFnameAndLname(String fname, String lname);

List<Employee> findByAgeBetween(Integer age1, Integer age2);

List<Employee> findBySalaryLessThan(Long salary);

List<Employee> fnameLike(String fname);

List<Employee> findByFnameConatining(String fname);

List<Employee> findByAgeOrderByDesc(Integer age);

List<Employee> findByDeptIn(List<String> depts);
}
