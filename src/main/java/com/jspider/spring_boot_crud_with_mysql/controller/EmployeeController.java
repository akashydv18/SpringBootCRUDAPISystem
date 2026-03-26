package com.jspider.spring_boot_crud_with_mysql.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jspider.spring_boot_crud_with_mysql.dto.EmployeeDto;
import com.jspider.spring_boot_crud_with_mysql.entity.Employee;
import com.jspider.spring_boot_crud_with_mysql.request_response.EmployeeRequestResponse;
import com.jspider.spring_boot_crud_with_mysql.service.EmployeeService;

@RestController
@RequestMapping(value= "/employee")
public class EmployeeController {

	@Autowired
	EmployeeService employeeService;
	
	@GetMapping(value= "/getTodayDate")
	 public String getTodaysDate() {
		 
		System.out.println("Today date is from employee controller "+LocalDate.now());
		
		 return "Today date is "+LocalDate.now();
	 }
	
	@PostMapping(value= "/saveEmployee")
	public EmployeeDto saveEmployeeController(@RequestBody @Validated EmployeeDto employeeDto) {
		
		/*Employee employee= EmployeeRequestResponse.convertToEmployee(employeeDto);
		
		Employee emp= employeeService.saveEmployeeService(employee);
		
		EmployeeDto empDto= EmployeeRequestResponse.convertToEmployeeDto(emp);
		
		return empDto; */
		
		return EmployeeRequestResponse.convertToEmployeeDto(employeeService.saveEmployeeService(EmployeeRequestResponse.convertToEmployee(employeeDto)));
		
		
	}
	
	@PostMapping(value= "/saveAllEmployee")
	public List<EmployeeDto> saveAllEmployeeController(@RequestBody List<EmployeeDto> employeeDto){
		
		List<Employee> employees= new ArrayList<>();
		
		for(EmployeeDto empDto: employeeDto) {
			
			employees.add(EmployeeRequestResponse.convertToEmployee(empDto));
		}
	
		List<Employee> employee2= employeeService.saveAllEmployeeService(employees);
		
		List<EmployeeDto> employeeDto2= new ArrayList<>();
		
		for(Employee emp: employee2) {
			
			employeeDto2.add(EmployeeRequestResponse.convertToEmployeeDto(emp));
			
		}
		
		return employeeDto2;
		
	}
	
		
	
	@DeleteMapping(value= "/deleteEmployeeById/{id}")
	public ResponseEntity<?> deleteEmployeeByIdController(@PathVariable Integer id){
					
	  return employeeService.deleteEmployeeByIdService(id)?ResponseEntity.ok("Deleted"):ResponseEntity.ok("Not Deleted");
			
		
	}
	
	@GetMapping("/getEmployeeById/{id}")
	public EmployeeDto getEmployeeByIdController(@PathVariable Integer id) {

	    Employee employee = employeeService.getEmployeeByIdService(id);

	    return employee != null 
	            ? EmployeeRequestResponse.convertToEmployeeDto(employee)
	            : null;
	}
	
	@GetMapping(value= "/getEmpByPageNumber/{pageNumber}")
    public Page<Employee> getEmployeeByPageNumberService(@PathVariable int pageNumber){
		return employeeService.getEmployeeByPageNumberService(pageNumber);
		
	}
	
	@GetMapping(value= "/sortEmployeeAsc/{attributeName}")
	public List<Employee> sortEmployeeAsc(@PathVariable  String attributeName){
		return employeeService.sortEmployeeAsc(attributeName);
		
	}
	
	@GetMapping(value= "/sortEmployeeDesc/{attributeName}")
	public List<Employee> sortEmployeeDesc(@PathVariable  String attributeName){
		return employeeService.sortEmployeeDesc(attributeName);
		
	}
	
	@GetMapping(value= "/getEmployeeBySalary/{salary}")
	public List<Employee> getEmployeeBySalaryService(@PathVariable double salary){
		return employeeService.getEmployeeBySalaryService(salary);	
		
	}
	
	@DeleteMapping(value= "/deleteEmpByEmail/{email}")
    public boolean deleteEmployeeByEmailService(@PathVariable String email) {
    	
    	return employeeService.deleteEmployeeByEmailService(email);
    }
    }


