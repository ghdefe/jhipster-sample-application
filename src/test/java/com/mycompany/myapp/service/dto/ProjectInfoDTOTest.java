package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProjectInfoDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProjectInfoDTO.class);
        ProjectInfoDTO projectInfoDTO1 = new ProjectInfoDTO();
        projectInfoDTO1.setId(1L);
        ProjectInfoDTO projectInfoDTO2 = new ProjectInfoDTO();
        assertThat(projectInfoDTO1).isNotEqualTo(projectInfoDTO2);
        projectInfoDTO2.setId(projectInfoDTO1.getId());
        assertThat(projectInfoDTO1).isEqualTo(projectInfoDTO2);
        projectInfoDTO2.setId(2L);
        assertThat(projectInfoDTO1).isNotEqualTo(projectInfoDTO2);
        projectInfoDTO1.setId(null);
        assertThat(projectInfoDTO1).isNotEqualTo(projectInfoDTO2);
    }
}
