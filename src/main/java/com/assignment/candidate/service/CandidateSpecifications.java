package com.assignment.candidate.service;

import com.assignment.candidate.model.Candidate;
import org.springframework.data.jpa.domain.Specification;

public final class CandidateSpecifications {

    private CandidateSpecifications() {
    }

    public static Specification<Candidate> keyword(String keyword) {
        return (root, query, cb) -> {
            if (keyword == null || keyword.isBlank()) {
                return cb.conjunction();
            }
            String likeKeyword = "%" + keyword.trim().toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("firstName")), likeKeyword),
                    cb.like(cb.lower(root.get("lastName")), likeKeyword),
                    cb.like(cb.lower(root.get("email")), likeKeyword),
                    cb.like(cb.lower(root.get("currentCompany")), likeKeyword),
                    cb.like(cb.lower(root.get("desiredRole")), likeKeyword),
                    cb.like(cb.lower(root.get("city")), likeKeyword),
                    cb.like(cb.lower(root.get("country")), likeKeyword),
                    cb.like(cb.lower(root.get("skills")), likeKeyword)
            );
        };
    }

    public static Specification<Candidate> cityEquals(String city) {
        return (root, query, cb) -> {
            if (city == null || city.isBlank()) {
                return cb.conjunction();
            }
            return cb.equal(cb.lower(root.get("city")), city.trim().toLowerCase());
        };
    }

    public static Specification<Candidate> countryEquals(String country) {
        return (root, query, cb) -> {
            if (country == null || country.isBlank()) {
                return cb.conjunction();
            }
            return cb.equal(cb.lower(root.get("country")), country.trim().toLowerCase());
        };
    }

    public static Specification<Candidate> hasSkill(String skill) {
        return (root, query, cb) -> {
            if (skill == null || skill.isBlank()) {
                return cb.conjunction();
            }
            String likeSkill = "%" + skill.trim().toLowerCase() + "%";
            return cb.like(cb.lower(root.get("skills")), likeSkill);
        };
    }

    public static Specification<Candidate> minExperience(Integer minExperience) {
        return (root, query, cb) -> {
            if (minExperience == null) {
                return cb.conjunction();
            }
            return cb.greaterThanOrEqualTo(root.get("yearsOfExperience"), minExperience);
        };
    }

    public static Specification<Candidate> maxExperience(Integer maxExperience) {
        return (root, query, cb) -> {
            if (maxExperience == null) {
                return cb.conjunction();
            }
            return cb.lessThanOrEqualTo(root.get("yearsOfExperience"), maxExperience);
        };
    }
}
