package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.OperateEnvAsserts.*;
import static com.mycompany.myapp.domain.OperateEnvTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OperateEnvMapperTest {

    private OperateEnvMapper operateEnvMapper;

    @BeforeEach
    void setUp() {
        operateEnvMapper = new OperateEnvMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getOperateEnvSample1();
        var actual = operateEnvMapper.toEntity(operateEnvMapper.toDto(expected));
        assertOperateEnvAllPropertiesEquals(expected, actual);
    }
}
