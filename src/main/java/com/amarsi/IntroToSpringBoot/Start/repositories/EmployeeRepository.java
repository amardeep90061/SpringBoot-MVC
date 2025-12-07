package com.amarsi.IntroToSpringBoot.Start.repositories;

import com.amarsi.IntroToSpringBoot.Start.entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity,Long> {
}
