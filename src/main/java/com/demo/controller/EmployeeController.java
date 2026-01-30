package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.Employee;
import com.demo.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/emp")
public class EmployeeController {

	private EmployeeService service;
	@Autowired
	public EmployeeController(EmployeeService service) {
		// TODO Auto-generated constructor stub
		this.service=service;
	}
	
	//add employee-----------------------
	@PostMapping("/add")                  //http://localhost//api/emp/add
	public ResponseEntity<Employee> addEmployee(@Valid @RequestBody Employee emp){
		Employee saved=service.addEmployee(emp);
		return new ResponseEntity<>(saved,HttpStatus.CREATED);
	}
	
	
	
	//update employee-------------------------     //http://localhost//api/emp/1
		@PutMapping("/{id}")                      
		public ResponseEntity<Employee> updateEmployee(@PathVariable("id")Long id, @Valid @RequestBody Employee emp){
			
			Employee updated=service.updateEmployee(id, emp);
			return ResponseEntity.ok(updated);
			
		}
	//get Employee id
		@GetMapping("/{id}")
		public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") Long empid){
			
			Employee empgot=service.getEmployeeById(empid);
			return ResponseEntity.ok(empgot);
		}
		
		//delete employee 
		@DeleteMapping("/{id}")
		public ResponseEntity<Void> deleteEmployeeById(@PathVariable("id") Long empid){
			service.deleteEmployeeById(empid);
			return ResponseEntity.noContent().build();
		}
		//getAllEmployees 
		@GetMapping("/getAll")
		public ResponseEntity<List<Employee>> getAllEmployees(){
			List<Employee> list=service.getAllEmployees();
			return ResponseEntity.ok(list);
		}	
}