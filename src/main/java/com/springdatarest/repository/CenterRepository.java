package com.springdatarest.repository;

import com.springdatarest.model.Centre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "centers")
public interface CenterRepository extends JpaRepository<Centre, Long> {
}
