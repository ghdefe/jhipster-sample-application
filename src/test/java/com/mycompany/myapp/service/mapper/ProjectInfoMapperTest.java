package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.ProjectInfoAsserts.*;
import static com.mycompany.myapp.domain.ProjectInfoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProjectInfoMapperTest {

    private ProjectInfoMapper projectInfoMapper;

    @BeforeEach
    void setUp() {
        projectInfoMapper = new ProjectInfoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProjectInfoSample1();
        var actual = projectInfoMapper.toEntity(projectInfoMapper.toDto(expected));
        assertProjectInfoAllPropertiesEquals(expected, actual);
    }
}
