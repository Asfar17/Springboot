package com.programming.cms.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.programming.cms.model.UserComplaint;

@Repository
public interface UserComplaintRepository extends JpaRepository<UserComplaint, Long> {
}

