package com.itvdn.spring_data_jpa_demo.itvdn.core.repository;

import com.itvdn.spring_data_jpa_demo.itvdn.core.entity.Company;
import com.itvdn.spring_data_jpa_demo.itvdn.core.entity.Job;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends ListCrudRepository<Job, Long>, JpaSpecificationExecutor<Job> {

    List<Job> findAllByTitleContainsIgnoreCase(String title);

    List<Job> findAllByTitleContainsIgnoreCaseAndCompanyOrderByMaxSalaryDesc(String title, Company company);

    @Query(nativeQuery = true,
            value = """
                    SELECT * FROM job
                    WHERE upper(title) LIKE CONCAT('%', UPPER(:p_title), '%')
                    AND company_name = :#{#p_company.name()}
                    """)
    List<Job> findAllByFilter(@Param("p_title") String title, @Param("p_company") Company company, Pageable page);
}