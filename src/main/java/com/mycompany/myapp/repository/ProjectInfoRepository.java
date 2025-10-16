package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.ProjectInfo;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProjectInfo entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ProjectInfoRepository extends JpaRepository<ProjectInfo, Long> {}
