package org.modular.playground.readinglist.infrastructure.telemetry;

import io.quarkus.runtime.annotations.RegisterForReflection;

/** Preserve the reflective OS bean methods used by OTel's native CPU metrics. */
@RegisterForReflection(classNames = "com.sun.management.OperatingSystemMXBean", fields = false)
public final class NativeMetricsReflection {
    private NativeMetricsReflection() {
    }
}
