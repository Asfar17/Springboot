package com.programming.cms.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.programming.cms.model.Model;

@Repository
public interface Repo extends JpaRepository<Model, Long> {
	Model findByEmail(String email);
}
