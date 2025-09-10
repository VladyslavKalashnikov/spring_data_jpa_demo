package com.itvdn.spring_data_jpa_demo.itvdn.core.service;

import com.itvdn.spring_data_jpa_demo.itvdn.core.entity.Company;
import com.itvdn.spring_data_jpa_demo.itvdn.core.entity.Job;
import com.itvdn.spring_data_jpa_demo.itvdn.core.entity.Job_;
import com.itvdn.spring_data_jpa_demo.itvdn.core.repository.JobRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JdbcTemplate jdbcTemplate;
    private final JobRepository jobRepository;
    private final EntityManager em;

    public List<Job> findAll() {
        return jdbcTemplate.query("""
                SELECT id,
                       company_name AS company,
                       experience,
                       title,
                       max_salary,
                       min_salary
                FROM job
                """, BeanPropertyRowMapper.newInstance(Job.class));
    }

    public List<Job> listAll() {
        return jobRepository.findAll();
    }

    public List<Job> findAllByTitle(String title) {
        return jobRepository.findAllByTitleContainsIgnoreCase(title);
    }

    public List<Job> findAllByTitleAndCompany(String title, Company company) {
        return jobRepository.findAllByTitleContainsIgnoreCaseAndCompanyOrderByMaxSalaryDesc(title, company);
    }

    public List<Job> findAllByFilter(String title, Company company) {
        return jobRepository.findAllByFilter(title, company,
                PageRequest.of(0, 10, Sort.by(Sort.Direction.DESC, "max_salary")));
    }

    public List<Job> findAllByDynamicFilter(String title, Company company) {
        final var cb = em.getCriteriaBuilder();
        final var cq = cb.createQuery(Job.class);
        var root = cq.from(Job.class);

        List<Predicate> predicates = new ArrayList<>();
        if (StringUtils.hasText(title)) {
            predicates.add(cb.like(cb.upper(root.get(Job_.TITLE)), "%" + title.toUpperCase() + "%"));
        }

        if (company != null) {
            predicates.add(cb.equal(root.get(Job_.COMPANY), company));
        }

        return em.createQuery(cq.where(predicates.toArray(Predicate[]::new))).getResultList();
    }

    public List<Job> findAllByDynamicFilterV2(String title, Company company) {
        return jobRepository.findAll(Specification.allOf(
                (root, query, cb) -> {
                    if (!StringUtils.hasText(title)) {
                        return null;
                    }
                    return cb.like(cb.upper(root.get(Job_.TITLE)), "%" + title.toUpperCase() + "%");
                },
                (root, query, criteriaBuilder) -> {
                    if (company == null) {
                        return null;
                    }
                    return criteriaBuilder.equal(root.get(Job_.COMPANY), company);
                }
        ));
    }
}