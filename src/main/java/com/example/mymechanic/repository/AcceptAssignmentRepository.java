package com.example.mymechanic.repository;

import com.example.mymechanic.model.AcceptAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AcceptAssignmentRepository  extends JpaRepository<AcceptAssignment,Integer> {
}
