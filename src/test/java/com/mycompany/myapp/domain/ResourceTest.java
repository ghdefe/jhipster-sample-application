package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.OperateEnvTestSamples.*;
import static com.mycompany.myapp.domain.ProjectInfoTestSamples.*;
import static com.mycompany.myapp.domain.ResourceTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ResourceTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Resource.class);
        Resource resource1 = getResourceSample1();
        Resource resource2 = new Resource();
        assertThat(resource1).isNotEqualTo(resource2);

        resource2.setId(resource1.getId());
        assertThat(resource1).isEqualTo(resource2);

        resource2 = getResourceSample2();
        assertThat(resource1).isNotEqualTo(resource2);
    }

    @Test
    void projectInfoTest() {
        Resource resource = getResourceRandomSampleGenerator();
        ProjectInfo projectInfoBack = getProjectInfoRandomSampleGenerator();

        resource.addProjectInfo(projectInfoBack);
        assertThat(resource.getProjectInfos()).containsOnly(projectInfoBack);

        resource.removeProjectInfo(projectInfoBack);
        assertThat(resource.getProjectInfos()).doesNotContain(projectInfoBack);

        resource.projectInfos(new HashSet<>(Set.of(projectInfoBack)));
        assertThat(resource.getProjectInfos()).containsOnly(projectInfoBack);

        resource.setProjectInfos(new HashSet<>());
        assertThat(resource.getProjectInfos()).doesNotContain(projectInfoBack);
    }

    @Test
    void operateEnvTest() {
        Resource resource = getResourceRandomSampleGenerator();
        OperateEnv operateEnvBack = getOperateEnvRandomSampleGenerator();

        resource.addOperateEnv(operateEnvBack);
        assertThat(resource.getOperateEnvs()).containsOnly(operateEnvBack);

        resource.removeOperateEnv(operateEnvBack);
        assertThat(resource.getOperateEnvs()).doesNotContain(operateEnvBack);

        resource.operateEnvs(new HashSet<>(Set.of(operateEnvBack)));
        assertThat(resource.getOperateEnvs()).containsOnly(operateEnvBack);

        resource.setOperateEnvs(new HashSet<>());
        assertThat(resource.getOperateEnvs()).doesNotContain(operateEnvBack);
    }
}
