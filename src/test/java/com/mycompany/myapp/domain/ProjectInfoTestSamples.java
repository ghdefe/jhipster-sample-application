package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ProjectInfoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static ProjectInfo getProjectInfoSample1() {
        return new ProjectInfo()
            .id(1L)
            .projectCode("projectCode1")
            .projectName("projectName1")
            .projectNameZh("projectNameZh1")
            .projectDescribe("projectDescribe1")
            .tenantId(1L)
            .groupId(1L)
            .delFlag(1)
            .createById("createById1")
            .createByName("createByName1")
            .lastModifierId("lastModifierId1")
            .lastModifierName("lastModifierName1");
    }

    public static ProjectInfo getProjectInfoSample2() {
        return new ProjectInfo()
            .id(2L)
            .projectCode("projectCode2")
            .projectName("projectName2")
            .projectNameZh("projectNameZh2")
            .projectDescribe("projectDescribe2")
            .tenantId(2L)
            .groupId(2L)
            .delFlag(2)
            .createById("createById2")
            .createByName("createByName2")
            .lastModifierId("lastModifierId2")
            .lastModifierName("lastModifierName2");
    }

    public static ProjectInfo getProjectInfoRandomSampleGenerator() {
        return new ProjectInfo()
            .id(longCount.incrementAndGet())
            .projectCode(UUID.randomUUID().toString())
            .projectName(UUID.randomUUID().toString())
            .projectNameZh(UUID.randomUUID().toString())
            .projectDescribe(UUID.randomUUID().toString())
            .tenantId(longCount.incrementAndGet())
            .groupId(longCount.incrementAndGet())
            .delFlag(intCount.incrementAndGet())
            .createById(UUID.randomUUID().toString())
            .createByName(UUID.randomUUID().toString())
            .lastModifierId(UUID.randomUUID().toString())
            .lastModifierName(UUID.randomUUID().toString());
    }
}
