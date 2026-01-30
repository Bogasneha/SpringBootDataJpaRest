package com.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.demo.dao.EmployeeDao;
import com.demo.model.Employee;
import com.demo.service.EmployeeServiceImpl;

public class TestEmployeeService {

	@Mock
	private EmployeeDao dao;
	@InjectMocks
	private EmployeeServiceImpl service;

	private Employee emp;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);// deploying mockito annotations to start
		emp = new Employee();
		emp.setEmpid(1L);
		emp.setEmpname("sai");
		emp.setEmpsal(30000L);
		emp.setEmpadd("Hyd");
	}

	@Test
	void testAddEmployee() {
		when(dao.save(emp)).thenReturn(emp);
		Employee result = service.addEmployee(emp);

		assertNotNull(result);
		assertEquals("sai", result.getEmpname());
		verify(dao, times(1)).save(emp);
	}

	@Test
	void testUpdateEmployee() {
		Employee updated = new Employee();
		updated.setEmpname("sai");
		updated.setEmpsal(30000L);
		updated.setEmpadd("hyd");

		when(dao.findById(1L)).thenReturn(Optional.of(emp));
		when(dao.save(any(Employee.class))).thenReturn(updated);

		Employee result = service.updateEmployee(1L, updated);
		assertEquals("sai", result.getEmpname());
		verify(dao).findById(1L);
		verify(dao).save(emp);
	}
	
	@Test
	void testGetEmployeeById() {
		when(dao.findById(1L)).thenReturn(Optional.of(emp));
		Employee result= service.getEmployeeById(1L);
		assertEquals("sai",result.getEmpname());
		verify(dao).findById(1L);
	}
	@Test
	void testDeleteEmployeeById() {
		doNothing().when(dao).deleteById(1L);
		service.deleteEmployeeById(1L);
		verify(dao).deleteById(1L);
	}
}