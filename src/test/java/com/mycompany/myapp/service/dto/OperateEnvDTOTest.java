package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OperateEnvDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(OperateEnvDTO.class);
        OperateEnvDTO operateEnvDTO1 = new OperateEnvDTO();
        operateEnvDTO1.setId(1L);
        OperateEnvDTO operateEnvDTO2 = new OperateEnvDTO();
        assertThat(operateEnvDTO1).isNotEqualTo(operateEnvDTO2);
        operateEnvDTO2.setId(operateEnvDTO1.getId());
        assertThat(operateEnvDTO1).isEqualTo(operateEnvDTO2);
        operateEnvDTO2.setId(2L);
        assertThat(operateEnvDTO1).isNotEqualTo(operateEnvDTO2);
        operateEnvDTO1.setId(null);
        assertThat(operateEnvDTO1).isNotEqualTo(operateEnvDTO2);
    }
}
