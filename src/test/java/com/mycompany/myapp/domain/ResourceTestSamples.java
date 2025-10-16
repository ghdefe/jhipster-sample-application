package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ResourceTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Resource getResourceSample1() {
        return new Resource().id(1L).name("name1").label("label1").type(1);
    }

    public static Resource getResourceSample2() {
        return new Resource().id(2L).name("name2").label("label2").type(2);
    }

    public static Resource getResourceRandomSampleGenerator() {
        return new Resource()
            .id(longCount.incrementAndGet())
            .name(UUID.randomUUID().toString())
            .label(UUID.randomUUID().toString())
            .type(intCount.incrementAndGet());
    }
}
