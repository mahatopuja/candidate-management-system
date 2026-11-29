package com.assignment.candidate.service;

import com.assignment.candidate.dto.CandidateRequest;
import com.assignment.candidate.dto.CandidateResponse;
import com.assignment.candidate.model.Candidate;

public final class CandidateMapper {

    private CandidateMapper() {
    }

    public static Candidate toEntity(CandidateRequest request) {
        Candidate candidate = new Candidate();
        applyRequest(candidate, request);
        return candidate;
    }

    public static void applyRequest(Candidate candidate, CandidateRequest request) {
        candidate.setFirstName(trimOrNull(request.getFirstName()));
        candidate.setLastName(trimOrNull(request.getLastName()));
        candidate.setEmail(normalizeEmail(request.getEmail()));
        candidate.setPhone(trimOrNull(request.getPhone()));
        candidate.setSkills(trimOrNull(request.getSkills()));
        candidate.setYearsOfExperience(request.getYearsOfExperience());
        candidate.setCurrentCompany(trimOrNull(request.getCurrentCompany()));
        candidate.setDesiredRole(trimOrNull(request.getDesiredRole()));
        candidate.setCity(trimOrNull(request.getCity()));
        candidate.setCountry(trimOrNull(request.getCountry()));
    }

    public static CandidateResponse toResponse(Candidate candidate) {
        CandidateResponse response = new CandidateResponse();
        response.setId(candidate.getId());
        response.setFirstName(candidate.getFirstName());
        response.setLastName(candidate.getLastName());
        response.setEmail(candidate.getEmail());
        response.setPhone(candidate.getPhone());
        response.setSkills(candidate.getSkills());
        response.setYearsOfExperience(candidate.getYearsOfExperience());
        response.setCurrentCompany(candidate.getCurrentCompany());
        response.setDesiredRole(candidate.getDesiredRole());
        response.setCity(candidate.getCity());
        response.setCountry(candidate.getCountry());
        response.setCreatedAt(candidate.getCreatedAt());
        response.setUpdatedAt(candidate.getUpdatedAt());
        return response;
    }

    private static String trimOrNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    private static String normalizeEmail(String value) {
        String normalized = trimOrNull(value);
        return normalized == null ? null : normalized.toLowerCase();
    }
}
