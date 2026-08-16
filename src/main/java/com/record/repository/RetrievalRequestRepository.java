package com.record.repository;


import com.record.Entity.RetrievalRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository 
// By extending JpaRepository, Spring gives us save(), findAll(), findById() automatically!
public interface RetrievalRequestRepository extends JpaRepository<RetrievalRequest, Long> {
}