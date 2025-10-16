package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.ProjectInfoTestSamples.*;
import static com.mycompany.myapp.domain.ResourceTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ProjectInfoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProjectInfo.class);
        ProjectInfo projectInfo1 = getProjectInfoSample1();
        ProjectInfo projectInfo2 = new ProjectInfo();
        assertThat(projectInfo1).isNotEqualTo(projectInfo2);

        projectInfo2.setId(projectInfo1.getId());
        assertThat(projectInfo1).isEqualTo(projectInfo2);

        projectInfo2 = getProjectInfoSample2();
        assertThat(projectInfo1).isNotEqualTo(projectInfo2);
    }

    @Test
    void resourceTest() {
        ProjectInfo projectInfo = getProjectInfoRandomSampleGenerator();
        Resource resourceBack = getResourceRandomSampleGenerator();

        projectInfo.addResource(resourceBack);
        assertThat(projectInfo.getResources()).containsOnly(resourceBack);
        assertThat(resourceBack.getProjectInfos()).containsOnly(projectInfo);

        projectInfo.removeResource(resourceBack);
        assertThat(projectInfo.getResources()).doesNotContain(resourceBack);
        assertThat(resourceBack.getProjectInfos()).doesNotContain(projectInfo);

        projectInfo.resources(new HashSet<>(Set.of(resourceBack)));
        assertThat(projectInfo.getResources()).containsOnly(resourceBack);
        assertThat(resourceBack.getProjectInfos()).containsOnly(projectInfo);

        projectInfo.setResources(new HashSet<>());
        assertThat(projectInfo.getResources()).doesNotContain(resourceBack);
        assertThat(resourceBack.getProjectInfos()).doesNotContain(projectInfo);
    }
}
