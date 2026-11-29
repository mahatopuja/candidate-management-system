package com.assignment.candidate.service;

import com.assignment.candidate.dto.CandidateRequest;
import com.assignment.candidate.dto.CandidateResponse;
import com.assignment.candidate.exception.DuplicateEmailException;
import com.assignment.candidate.exception.ResourceNotFoundException;
import com.assignment.candidate.model.Candidate;
import com.assignment.candidate.repository.CandidateRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CandidateService {

    private final CandidateRepository candidateRepository;

    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    public CandidateResponse create(CandidateRequest request) {
        String normalizedEmail = request.getEmail().trim().toLowerCase();
        if (candidateRepository.existsByEmail(normalizedEmail)) {
            throw new DuplicateEmailException("Candidate with this email already exists");
        }

        Candidate candidate = CandidateMapper.toEntity(request);
        Candidate saved = candidateRepository.save(candidate);
        return CandidateMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public CandidateResponse getById(Long id) {
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found: " + id));
        return CandidateMapper.toResponse(candidate);
    }

    public CandidateResponse update(Long id, CandidateRequest request) {
        Candidate existing = candidateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found: " + id));

        String normalizedEmail = request.getEmail().trim().toLowerCase();
        if (!existing.getEmail().equalsIgnoreCase(normalizedEmail)
                && candidateRepository.existsByEmail(normalizedEmail)) {
            throw new DuplicateEmailException("Candidate with this email already exists");
        }

        CandidateMapper.applyRequest(existing, request);
        Candidate saved = candidateRepository.save(existing);
        return CandidateMapper.toResponse(saved);
    }

    public void delete(Long id) {
        if (!candidateRepository.existsById(id)) {
            throw new ResourceNotFoundException("Candidate not found: " + id);
        }
        candidateRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Page<CandidateResponse> search(
            String keyword,
            String skill,
            String city,
            String country,
            Integer minExperience,
            Integer maxExperience,
            Pageable pageable
    ) {
        if (minExperience != null && maxExperience != null && minExperience > maxExperience) {
            throw new IllegalArgumentException("minExperience cannot be greater than maxExperience");
        }

        Specification<Candidate> spec = Specification.where(CandidateSpecifications.keyword(keyword))
                .and(CandidateSpecifications.hasSkill(skill))
                .and(CandidateSpecifications.cityEquals(city))
                .and(CandidateSpecifications.countryEquals(country))
                .and(CandidateSpecifications.minExperience(minExperience))
                .and(CandidateSpecifications.maxExperience(maxExperience));

        return candidateRepository.findAll(spec, pageable).map(CandidateMapper::toResponse);
    }
}
