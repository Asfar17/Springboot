package com.programming.cms.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.programming.cms.model.Model;
import com.programming.cms.model.UserComplaint;
import com.programming.cms.repo.Repo;
import com.programming.cms.repo.UserComplaintRepository;
@Service
public class service {

    @Autowired
    Repo sur;
    private UserComplaintRepository complaintRepository;
    public Model postData(Model data) {
        // TODO Auto-generated method stub
        return sur.save(data); 
    }

   public List<Model> getAllData() {
        // TODO Auto-generated method stub
        return sur.findAll();
    }
   public UserComplaint postComplaint(UserComplaint complaint) {
       return complaintRepository.save(complaint);
   }

   // Get all complaints
   public List<UserComplaint> getAllComplaints() {
       return complaintRepository.findAll();
   }

   // Update a complaint by ID
   public UserComplaint updateComplaint(Long id, UserComplaint updatedComplaint) {
       return complaintRepository.findById(id)
           .map(complaint -> {
               complaint.setName(updatedComplaint.getName());
               complaint.setAge(updatedComplaint.getAge());
               complaint.setAddress(updatedComplaint.getAddress());
               complaint.setCity(updatedComplaint.getCity());
               complaint.setState(updatedComplaint.getState());
               complaint.setCountry(updatedComplaint.getCountry());
               complaint.setMobileNumber(updatedComplaint.getMobileNumber());
               complaint.setEmail(updatedComplaint.getEmail());
               complaint.setDate(updatedComplaint.getDate());
               complaint.setReason(updatedComplaint.getReason());
               complaint.setActionRequired(updatedComplaint.getActionRequired());
               complaint.setGpsLocation(updatedComplaint.getGpsLocation());
               complaint.setImages(updatedComplaint.getImages());
               complaint.setStatus(updatedComplaint.getStatus());
               return complaintRepository.save(complaint);
           })
           .orElseThrow(() -> new RuntimeException("Complaint not found with id " + id));
   }

   // Delete a complaint by ID
   public void deleteComplaint(Long id) {
       complaintRepository.deleteById(id);
   }
}
