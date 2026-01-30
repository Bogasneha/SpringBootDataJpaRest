
package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.EmployeeDao;
import com.demo.exceptions.ResourceNotFoundException;
import com.demo.model.Employee;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	
	//inject dao
	private EmployeeDao dao;
	@Autowired
	public EmployeeServiceImpl(EmployeeDao dao) {
		this.dao=dao;
	}
	
	@Override
	public Employee addEmployee(Employee emp) {
		// TODO Auto-generated method stub
		return dao.save(emp);
	}

	@Override
	public Employee updateEmployee(Long empid, Employee emp) {
		// TODO Auto-generated method stub
		
		Employee existemp=dao.findById(empid).orElseThrow(
				()->new ResourceNotFoundException("employee not found"+empid)
				);
		
	         existemp.setEmpadd(emp.getEmpadd());
	         existemp.setEmpname(emp.getEmpname());
	         existemp.setEmpsal(emp.getEmpsal());
		return dao.save(existemp);
	}

	@Override
	public Employee getEmployeeById(Long empid) {
		// TODO Auto-generated method stub
		return dao.findById(empid).get();
	}

	@Override
	public void deleteEmployeeById(Long empid) {
		// TODO Auto-generated method stub
		dao.deleteById(empid);
	}

	@Override
	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}

}
