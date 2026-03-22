package com.grewal.store.electric.repositories;


import com.grewal.store.electric.entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EmployeeRepository  extends JpaRepository<EmployeeEntity,Long> {


}
