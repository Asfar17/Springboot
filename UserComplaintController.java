package com.programming.cms.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.programming.cms.model.UserComplaint;
import com.programming.cms.repo.UserComplaintRepository;

@RestController
@CrossOrigin(origins="http://localhost:5000")
@RequestMapping("/complaint")
public class UserComplaintController {

    @Autowired
    private UserComplaintRepository userComplaintRepository;

    @PostMapping
    public UserComplaint submitComplaint(@RequestBody UserComplaint userComplaint) {
        return userComplaintRepository.save(userComplaint);
    }
}
