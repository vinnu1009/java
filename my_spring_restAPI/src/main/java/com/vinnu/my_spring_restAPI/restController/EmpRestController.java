package com.vinnu.my_spring_restAPI.restController;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vinnu.my_spring_restAPI.entity.Employee;

@RestController
@RequestMapping("/app")
public class EmpRestController {
	
	List<Employee> list = new ArrayList<Employee>();
	
	public EmpRestController() {
		
		list.add(new Employee(101, "king", 50000));
		list.add(new Employee(102, "scott", 40000));
		list.add(new Employee(103, "ford", 20000));
		list.add(new Employee(104, "ravi", 10000));
		
	
	}
	
	
	
	@GetMapping("/hello")
	public String hello() {

		return "Hello friends from REST API";

	}
	
	
	@GetMapping("/allEmp")
	public List<Employee> getAll(){
		
		return list;
	}
	
	@GetMapping("/getById/{x}")
	public Employee getById(@PathVariable int x) {
		
		for(Employee e : list) {
			if(e.getEid() == x) {
				
				return e;
			}
				
		}
		return null;
		
	}
	
	
	@PostMapping(value="/addEmp",consumes = "application/json",produces = "application/json")
	public Employee addEmp(@RequestBody Employee emp) {
		
		return emp;
		
		
	}

	
	
	


	
	
	
	
	
	
	

}
