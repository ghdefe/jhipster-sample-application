package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class OperateEnvTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static OperateEnv getOperateEnvSample1() {
        return new OperateEnv().id(1L).name("name1").type("type1").describe("describe1");
    }

    public static OperateEnv getOperateEnvSample2() {
        return new OperateEnv().id(2L).name("name2").type("type2").describe("describe2");
    }

    public static OperateEnv getOperateEnvRandomSampleGenerator() {
        return new OperateEnv()
            .id(longCount.incrementAndGet())
            .name(UUID.randomUUID().toString())
            .type(UUID.randomUUID().toString())
            .describe(UUID.randomUUID().toString());
    }
}
