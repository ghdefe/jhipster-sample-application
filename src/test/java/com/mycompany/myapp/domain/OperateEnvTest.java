package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.OperateEnvTestSamples.*;
import static com.mycompany.myapp.domain.ResourceTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class OperateEnvTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(OperateEnv.class);
        OperateEnv operateEnv1 = getOperateEnvSample1();
        OperateEnv operateEnv2 = new OperateEnv();
        assertThat(operateEnv1).isNotEqualTo(operateEnv2);

        operateEnv2.setId(operateEnv1.getId());
        assertThat(operateEnv1).isEqualTo(operateEnv2);

        operateEnv2 = getOperateEnvSample2();
        assertThat(operateEnv1).isNotEqualTo(operateEnv2);
    }

    @Test
    void resourceTest() {
        OperateEnv operateEnv = getOperateEnvRandomSampleGenerator();
        Resource resourceBack = getResourceRandomSampleGenerator();

        operateEnv.addResource(resourceBack);
        assertThat(operateEnv.getResources()).containsOnly(resourceBack);
        assertThat(resourceBack.getOperateEnvs()).containsOnly(operateEnv);

        operateEnv.removeResource(resourceBack);
        assertThat(operateEnv.getResources()).doesNotContain(resourceBack);
        assertThat(resourceBack.getOperateEnvs()).doesNotContain(operateEnv);

        operateEnv.resources(new HashSet<>(Set.of(resourceBack)));
        assertThat(operateEnv.getResources()).containsOnly(resourceBack);
        assertThat(resourceBack.getOperateEnvs()).containsOnly(operateEnv);

        operateEnv.setResources(new HashSet<>());
        assertThat(operateEnv.getResources()).doesNotContain(resourceBack);
        assertThat(resourceBack.getOperateEnvs()).doesNotContain(operateEnv);
    }
}
