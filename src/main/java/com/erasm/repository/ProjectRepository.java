package com.erasm.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erasm.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long>{

    Optional<Project> findByProjectCode(String projectCode);

    List<Project> findByStatus(String status);

}