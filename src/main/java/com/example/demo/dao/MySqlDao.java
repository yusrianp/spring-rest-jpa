package com.example.demo.dao;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class MySqlDao {
	
	@Autowired
	EmployeeRepository employeeRepository ;
	
	public int insertDataEmp(String name, String age, String department, String salary) {
		int rowcount = 0;

		try {
			
			Employee emp = new Employee(name, age, department, salary);
			
			employeeRepository.save(emp);
			
			rowcount = 1 ;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rowcount;

	}
	
	public int updateDataEmp(Long employee_id, String name, String age, String department, String salary) {
		int rowcount = 0;

		try {
			
			Employee emp = employeeRepository.findById(employee_id).orElseThrow(() -> new RuntimeException("Employee not found"));

			emp.setName(name);
			emp.setAge(age);
			emp.setDepartment(department);
			emp.setSalary(salary);
			emp.setUpdateDate(LocalDateTime.now());
			
			employeeRepository.save(emp);
			rowcount = 1 ;
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return rowcount;

	}
	
	public int deleteDataEmp(Long employee_id) {
		int rowcount = 0;

		try {
			
			Employee emp = employeeRepository.findById(employee_id).orElseThrow(() -> new RuntimeException("Employee not found"));


			employeeRepository.delete(emp);

			rowcount = 1 ;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rowcount;

	}
	
	public List<Employee> getListEmployee() {
		
		List<Employee> data = new ArrayList<>();
		
		try {
			
			data = employeeRepository.findAll();
						
		} catch (Exception e) {
			return data;
		}



		return data;
	}
	
	public Employee getDetailEmployee(Long employee_id) {
		
		Employee data = new Employee();

		try {
			
			data = employeeRepository.findById(employee_id).orElseThrow(() -> new RuntimeException("Employee not found"));

						
		} catch (Exception e) {
			return data;
		}
			
		return data;
	}
	
	public Employee getDetailEmployeeName(String name) {
		
		Employee data = new Employee();

		try {
			
			data = employeeRepository.searchByName(name);

						
		} catch (Exception e) {
			return data;
		}
			
		return data;
	}
	
	

}
