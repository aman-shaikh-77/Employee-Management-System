package com.SpringBoot.SpringBootTEL.repositories;

import com.SpringBoot.SpringBootTEL.entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity,Long> {

}

