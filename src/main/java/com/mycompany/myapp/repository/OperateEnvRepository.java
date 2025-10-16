package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.OperateEnv;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the OperateEnv entity.
 */
@SuppressWarnings("unused")
@Repository
public interface OperateEnvRepository extends JpaRepository<OperateEnv, Long> {}
