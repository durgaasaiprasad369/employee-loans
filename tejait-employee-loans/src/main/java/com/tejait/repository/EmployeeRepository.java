package com.tejait.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.tejait.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	public List<Employee> findByDept(String dept); //java- equals
	public List<Employee> findByFnameAndLname(String fname,String lname);
	public List<Employee> findByFnameOrLname(String fname,String lname);
	
	public List<Employee> findByAgeBetween(Integer age1,Integer age2);// range 22- 32
	public List<Employee> findBySalaryLessThan(Long salary); // salary<200000
	public List<Employee> findByAgeLessThanEqual(Integer age);// age<=25
	
	public List<Employee> findByFnameLike(String fname); // fname like %a%
	public List<Employee> findByFnameNotLike(String fname);// fname NotLike %a%
	
	public List<Employee> findByFnameStartingWith(String fname); // starts with T letter ve
	public List<Employee> findByFnameEndingWith(String fname);// ends with a
	
	public List<Employee> findByFnameContaining(String name);// conatins- sh
	public List<Employee> findByAgeOrderByFnameDesc(Integer age); // age(22) - fname descending
	
	public List<Employee> findByDeptNot(String dept);// java- not equal
	
	public List<Employee> findByDeptIn(List<String> depts);// java,sql,aws
	public List<Employee> findByDeptNotIn(List<String> depts);// java,sql,aws- remaining data
	
	
@Query("select e from Employee e")
public List<Employee> getAllEmployees();
	
@Query("select e from Employee e where e.fname=?1")
public List<Employee>	findByFirstName(String fname);

@Query("select e from Employee e where e.fname LIKE %?1%")
public List<Employee> likeData(String input);

@Query("select e from Employee e where concat(e.fname,e.lname,e.fullname,e.dept,e.age,e.salary,e.empCode) LIKE %?1%")
public List<Employee> searchData(String input);

public List<Employee>	findByFname(String fname);
//----------------SearchFilters Start-------------------------
public List<Employee> findByEmpCodeStartingWith(String empCode);
public List<Employee> findByEmpCodeEndingWith(String empCode);
public List<Employee> findByEmpCodeContaining(String empCode);
public List<Employee> findByEmpCodeNotContaining(String empCode);
public List<Employee> findByEmpCodeEquals(String empCode);
public List<Employee> findByEmpCodeNot(String empCode);
//----------------SearchFilters Ends-------------------------
}
