package com.programming.cms.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.programming.cms.model.Model;
import com.programming.cms.repo.Repo;
import com.programming.cms.service.service;



@RestController
@CrossOrigin(origins="http://localhost:3000")
public class Controller {

	@Autowired
	service sus;
	
	@Autowired
	Repo sur;
	
	@PostMapping("/reg")
	public Model post(@RequestBody Model data) {
		return sus.postData(data);
	}
	
	@PostMapping("/login")
    public Model loginUser(@RequestBody Model loginDetails) {
		Model user= sur.findByEmail(loginDetails.getEmail());
        if (user != null && user.getPassword().equals(loginDetails.getPassword())) {
            return user;
        } else {
            throw new RuntimeException("Invalid login credentials");
        }
    }
	
	@GetMapping("/get")
	public List<Model> getData(){
		return sus.getAllData();
	}
}
