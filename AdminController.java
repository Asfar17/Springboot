package com.programming.cms.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.programming.cms.model.UserComplaint;
import com.programming.cms.service.ComplaintService;


@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private ComplaintService complaintService;

    @GetMapping("/complaint")
    public List<UserComplaint> getComplaints() {
        return complaintService.getAllComplaints();
    }

    @PostMapping("/complaint/{id}/update")
    public ResponseEntity<?> updateComplaint(@PathVariable Long id, @RequestBody UserComplaint updatedComplaint) {
    	UserComplaint complaint = complaintService.updateComplaint(id, updatedComplaint);
        return ResponseEntity.ok(complaint);
    }

    @PostMapping("/complaint/{id}/complete")
    public ResponseEntity<?> markAsCompleted(@PathVariable Long id) {
        complaintService.markAsCompleted(id);
        return ResponseEntity.ok("Complaint marked as completed");
    }

    @PostMapping("/complaint/{id}/resolve")
    public ResponseEntity<?> markAsResolved(@PathVariable Long id) {
        complaintService.markAsResolved(id);
        return ResponseEntity.ok("Complaint marked as resolved");
    }
}

