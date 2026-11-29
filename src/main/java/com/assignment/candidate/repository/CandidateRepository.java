package com.assignment.candidate.repository;

import com.assignment.candidate.model.Candidate;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CandidateRepository extends JpaRepository<Candidate, Long>, JpaSpecificationExecutor<Candidate> {
    boolean existsByEmail(String email);

    Optional<Candidate> findByEmail(String email);
}
