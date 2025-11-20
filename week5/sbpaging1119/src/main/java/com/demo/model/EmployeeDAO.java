package com.demo.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class EmployeeDAO {
	@Autowired
    EmployeeRepository repository;
    
	public Employee  findByEmployeeNumber(Integer no) {
		Optional<Employee> found= repository.findById(no);
		if(found.isPresent())
			return found.get();
		else
			return null;
	}
 	
    public List<Employee> getAllEmployees(Integer pageNo, Integer pageSize, String sortBy)
    {
        Pageable paging = PageRequest.of(pageNo, pageSize, Sort.by(sortBy));
 
        Page<Employee> pagedResult = repository.findAll(paging);
         
        if(pagedResult.hasContent()) {
            return pagedResult.getContent();
        } else {
            return new ArrayList<Employee>();
        }
    }
    
    public Employee createOrUpdateEmployee(Employee entity) 
    {
        Optional<Employee> employee = repository.findById(entity.getEmployeeNumber());
         
        if(employee.isPresent())
        {
            Employee newEntity = employee.get();
            newEntity.setEmail(entity.getEmail());
            newEntity.setFirstName(entity.getFirstName());
            newEntity.setLastName(entity.getLastName());
 
            newEntity = repository.save(newEntity);
            System.out.println("modified employee "+newEntity); 
            return newEntity;
        } else {
            entity = repository.save(entity);
            System.out.println("add new employee "+entity);
            return entity;
        }
    }     


}
