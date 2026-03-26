package com.jspider.spring_boot_crud_with_mysql.request_response;


import com.jspider.spring_boot_crud_with_mysql.dto.EmployeeDto;
import com.jspider.spring_boot_crud_with_mysql.entity.Employee;

public class EmployeeRequestResponse {

	public static Employee convertToEmployee(EmployeeDto employeeDto) {

		Employee employee = new Employee();
		
		employee.setId(employeeDto.getId());
		employee.setName(employeeDto.getName());
		employee.setEmail(employeeDto.getEmail());
		employee.setPassword(employeeDto.getPassword());
		employee.setDepartment(employeeDto.getDepartment());
		employee.setSalary(employeeDto.getSalary());
		
		
		return employee;
		
	}
	
	public static EmployeeDto convertToEmployeeDto(Employee employee) {
		
		EmployeeDto empDto= new EmployeeDto();
		
		empDto.setId(employee.getId());
		empDto.setName(employee.getName());
		empDto.setEmail(employee.getEmail());
		empDto.setPassword(employee.getPassword());
		empDto.setDepartment(employee.getDepartment());
		empDto.setSalary(employee.getSalary());
		
		return empDto;
	}
	
}
