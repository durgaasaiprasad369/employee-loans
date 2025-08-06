package com.tejait.controller;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.domain.Page;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tejait.TejaITEmployeeLoansApplication;
import com.tejait.FactoryDesign.FactoryDesignPattern;
import com.tejait.builderdesignpattern.ApiResponse;
import com.tejait.globalExceptionHandling.DataNotFoundException;
import com.tejait.globalExceptionHandling.InvalidCredentialsExceptions;
import com.tejait.globalExceptionHandling.InvalidInputException;
import com.tejait.globalExceptionHandling.UserNotAvaialableException;
import com.tejait.model.Employee;
import com.tejait.service.EmployeeService;

@RestController
@RequestMapping("employee")
@CrossOrigin
public class EmployeeController {
    @Autowired
	EmployeeService service;
	
    public static final Logger logger=LogManager.getLogger(EmployeeController.class);
    
	//@RequestMapping(value = "saveEmp", method = RequestMethod.POST)

	@PostMapping("saveEmp")
	public ResponseEntity<Employee> saveEmployee(@RequestBody Employee emp){
		logger.debug("employee body {}", emp);
	Employee empBody=service.saveEmployee(emp);	
	ResponseEntity<Employee> res=new ResponseEntity<>(empBody, HttpStatus.OK);
		return res;
	}
	
	@RequestMapping(value = "updateEmp", method = RequestMethod.PUT)
	public ResponseEntity<Employee> updateEmployee(@RequestBody Employee emp){
		Employee empBody=service.saveEmployee(emp);
		return new ResponseEntity<>(empBody, HttpStatus.OK);
	}
	
	@RequestMapping(value = "deleteEmp/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<String> deleteEmployee(@PathVariable Integer id){
	service.deleteEmployeeById(id);
	return new ResponseEntity<>("deleted Sucessfully", HttpStatus.OK);
    }
	
	@RequestMapping(value = "getAll", method = RequestMethod.GET)
	public ResponseEntity<List<Employee>> getAllEmps(){
		List<Employee> list=service.getAllEmployees();
		for(Employee emp:list) {
			logger.debug(emp);
		}
		return new ResponseEntity<>(list, HttpStatus.OK);
	}
	@GetMapping("findByDept")
	public ResponseEntity<List<Employee>> findByDepartment(@RequestParam String dept){
		String dept2=null;
		List<Employee> deptemployees=null;
		    if(dept2==null) {
		    	logger.warn(" dept values is getting null, may it cuses for exception");
		    }
		    	try {
		    	deptemployees=service.findByDepartment(dept);
		    	}catch (NullPointerException e) {
		    		logger.error("facing error while fetching depts data");
		    		e.printStackTrace();
		    }
		return new ResponseEntity<>(deptemployees, HttpStatus.OK);
	}

	@GetMapping("findByFnameAndLname")
	public ResponseEntity<List<Employee>> findByFnameAndLname(@RequestParam String fname,@RequestParam String lname){
		List<Employee> list=service.findByFnameAndLname(fname,lname);
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	@GetMapping("findByAgeBetween/{age1}/{age2}")
	public ResponseEntity<List<Employee>> findByAgeBetween(@PathVariable Integer age1,@PathVariable Integer age2){
	List<Employee> ageBetweenList=service.findByAgeBetween(age1,age2);
	return new ResponseEntity<>(ageBetweenList, HttpStatus.OK);
	}

	@GetMapping("findBySalaryLessThan/{salary}")
	public ResponseEntity<List<Employee>> findBySalaryLessThan(@PathVariable Long salary){
		List<Employee> salaryLessThanList=service.findBySalaryLessThan(salary);
		return new ResponseEntity<>(salaryLessThanList, HttpStatus.OK);
	}

	@GetMapping("findByFnameLike")
	public ResponseEntity<List<Employee>> findByFnameLike(@RequestParam String fname){
		List<Employee> fnameLikeList=service.fnameLike("%"+fname+"%");
		return new ResponseEntity<>(fnameLikeList, HttpStatus.OK);
	}

	@GetMapping("findByFnameContains")
	public ResponseEntity<List<Employee>> findByFnameContains(@RequestParam String fname){
		List<Employee> fnameContainsList=service.findByFnameConatining(fname);
		return new ResponseEntity<>(fnameContainsList, HttpStatus.OK);
	}

	@GetMapping("findByAgeOrderByDesc/{age}")
	public ResponseEntity<List<Employee>> findByAgeOrderByDesc(@PathVariable Integer age){
		List<Employee> orderByList=service.findByAgeOrderByDesc(age);
		return new ResponseEntity<>(orderByList, HttpStatus.OK);
	}

	@GetMapping("findByDeptIn")
	public ResponseEntity<List<Employee>> findByDeptIn(@RequestParam List<String> depts){
		List<Employee> deptInList=service.findByDeptIn(depts);
		return new ResponseEntity<>(deptInList, HttpStatus.OK);
	}
	@RequestMapping(value = "getByFname", method = RequestMethod.GET)
	public ResponseEntity<List<Employee>> getAllEmps(@RequestParam String fname){
		List<Employee> list=service.getbyfname(fname);
		return new ResponseEntity<>(list, HttpStatus.OK);
	}
	
	@RequestMapping(value="pagination", method = RequestMethod.GET)
	public Page<Employee> getPagination(@RequestParam Integer pageNum,@RequestParam Integer recordSize){
		Page<Employee> pagination=service.getPagination(pageNum, recordSize);
	//	List<Employee> list=pagination.getContent();
		return pagination;
	}
	
	//filterType=endsWith?empCode=on
	@RequestMapping(value = "searchFilters", method = RequestMethod.GET)
	public ResponseEntity<List<Employee>> getAllEmps(@RequestParam String filterType,@RequestParam String empCode){
		List<Employee> list=service.serachFiltersData(filterType, empCode);
		return new ResponseEntity<>(list, HttpStatus.OK);
	}
	
	@RequestMapping(value = "search/{searchTerm}", method = RequestMethod.GET)
	public ResponseEntity<List<Employee>> searchEmployees(@PathVariable String searchTerm){
		List<Employee> list=service.searchEmployees(searchTerm);
		return new ResponseEntity<>(list, HttpStatus.OK);
	}
	
	@GetMapping("dataSorting")                                                                                   
	public ResponseEntity<List<Employee>> findSalaryLessaThan(@RequestParam String property,@RequestParam String orderType){
		List<Employee> list=service.findAllEmpsSorting(property,orderType);
		return new ResponseEntity<>(list, HttpStatus.OK);
	}
	
//	@RequestMapping(value="factoryDesign/{type}", method = RequestMethod.GET)
//	public ResponseEntity<String> factoryDesignPattern(@PathVariable String type) throws IOException{//type="pdf,docx,txt,xlsx";
//	var folder="C:\\Factory\\";	
//	FactoryDesignPattern fdp=new FactoryDesignPattern(type);
//	List<Employee> empList=service.getAllEmployees();
//	fdp.executeFileObjects(empList, folder);
//		return new ResponseEntity<>("SuccessFully Created Files", HttpStatus.OK);	
//	}
	
	@RequestMapping(value="factoryDesign/{type}", method = RequestMethod.GET)
	public ResponseEntity<byte[]> factoryDesignPattern(@PathVariable String type) throws IOException{//type="pdf,docx,txt,xlsx";
	var folder="C:\\Factory\\";	
	FactoryDesignPattern fdp=new FactoryDesignPattern(type);
	List<Employee> empList=service.getAllEmployees();
    byte[] fileData = fdp.executeFileObjects(empList, folder);
 
    HttpHeaders headers = new HttpHeaders();
    String mediaType = "";
    String fileName = "";

    switch (type.toLowerCase()) {
        case "xlsx":
            mediaType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
            fileName = "employee.xlsx";
            break;
        case "pdf":
            mediaType = "application/pdf";
            fileName = "employee.pdf";
            break;
        case "txt":
            mediaType = "text/plain";
            fileName = "employee.txt";
            break;
        case "docx":
            mediaType = "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
            fileName = "employee.docx";
            break;
        default:
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    headers.setContentType(MediaType.parseMediaType(mediaType));
    headers.setContentDisposition(ContentDisposition.builder("attachment").filename(fileName).build());
System.out.println("returning reposne entity...");
    return new ResponseEntity<>(fileData, headers, HttpStatus.OK);
	}
	
	
	
	
	
	
	
	
	
	@RequestMapping(value="existById/{id}",method = RequestMethod.GET)
	public ResponseEntity<Boolean> existById(@PathVariable Integer id) throws InvalidInputException{
		boolean result=service.existById(id);
		if(!result) {
	//	throw new IllegalAccessException();
			throw new UserNotAvaialableException();
		//	throw new InvalidInputException();
		//	throw new DataNotFoundException();
			//throw new InvalidCredentialsExceptions();
		}
		return new ResponseEntity<>(result, HttpStatus.OK);
	}
	
	@GetMapping("builderdesign")
	public ResponseEntity<ApiResponse> findAllwithApiResponse(@RequestHeader HttpHeaders headers){
		 ResponseEntity<ApiResponse> response=service.buildeResponse(headers);
		 return response;
	}
}
