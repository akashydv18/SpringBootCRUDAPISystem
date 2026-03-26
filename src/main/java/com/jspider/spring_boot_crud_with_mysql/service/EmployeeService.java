package com.jspider.spring_boot_crud_with_mysql.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.jspider.spring_boot_crud_with_mysql.entity.Employee;
import com.jspider.spring_boot_crud_with_mysql.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;
	
	
	public Employee saveEmployeeService(Employee employee) {
		
		return employeeRepository.saveAndFlush(employee);	
		
	}
	
	public List<Employee> saveAllEmployeeService(List<Employee> employees){
		return employeeRepository.saveAllAndFlush(employees);
		
	}
	
	public boolean deleteEmployeeByIdService(int id){
		
		if(employeeRepository.existsById(id)) {
			employeeRepository.deleteById(id);
			return true;
		}else {
			return false;
		}
		
	}
	
	
	public Employee getEmployeeByIdService(Integer id) {

              if(employeeRepository.existsById(id)) {
	    	
	    	Optional<Employee> optional= employeeRepository.findById(id);
	    	
	    	return employeeRepository.findById(id).get();
	    	
	    }else {
	    	throw new RuntimeException ("Employee with id "+id+ " not found....");
	    }
	}
	
	public Page<Employee> getEmployeeByPageNumberService(int pageNumber){
		
		
		return employeeRepository.findAll(PageRequest.of(pageNumber, 3));
		
	}
	
	public List<Employee> sortEmployeeAsc(String attributeName){
		
		return employeeRepository.findAll(Sort.by(Direction.ASC,attributeName));
	}
	
    public List<Employee> sortEmployeeDesc(String attributeName){
		
		return employeeRepository.findAll(Sort.by(Direction.DESC,attributeName));
	}
    
    public List<Employee> getEmployeeBySalaryService(double salary){
    	return employeeRepository.findBySalary(salary);
    	
    	
    }
    public boolean deleteEmployeeByEmailService(String email) {
    	
    	Optional<Employee> optional= employeeRepository.findByEmail(email);
    	
    	 if(optional.isPresent()) {
    		 employeeRepository.deleteByEmail(email);
    		 return true;
    		 
    	 }else {
    		 return false;
    	 }
    }
}
