package com.itvdn.spring_data_jpa_demo;

import com.itvdn.spring_data_jpa_demo.itvdn.core.entity.Company;
import com.itvdn.spring_data_jpa_demo.itvdn.core.service.JobService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
class SpringDataJpaDemoApplicationTests {

    @Autowired
    private JobService jobService;

    @Test
    void testGetAllJobsWithJdbcOnSuccess() {
        var jobs = jobService.findAll();
        assertFalse(jobs.isEmpty());
    }

    @Test
    void testGetAllJobsWithSpringDataOnSuccess() {
        var jobs = jobService.listAll();
        assertFalse(jobs.isEmpty());
    }

    @Test
    void testGetAllJobsByTitleWithSpringDataOnSuccess() {
        var jobs = jobService.findAllByTitle("ager");
        assertFalse(jobs.isEmpty());
    }

    @Test
    void testGetAllJobsByTitleAndCompanyWithSpringDataOnSuccess() {
        var jobs = jobService.findAllByTitleAndCompany("ager", Company.ORACLE);
        assertFalse(jobs.isEmpty());
    }

    @Test
    void testGetAllJobsByTitleAndCompanyWithNativeSqlAndPageableOnSuccess() {
        var jobs = jobService.findAllByFilter("ior", Company.UBER);
        assertFalse(jobs.isEmpty());
    }

    @Test
    void testGetAllJobsByTitleAndCompanyWithCriteriaOnSuccess() {
        var jobs = jobService.findAllByDynamicFilter("ior", null);
        assertFalse(jobs.isEmpty());
    }

    @Test
    void testGetAllJobsByTitleAndCompanyWithCriteriaV2OnSuccess() {
        var jobs = jobService.findAllByDynamicFilterV2("ior", null);
        assertFalse(jobs.isEmpty());
    }
}