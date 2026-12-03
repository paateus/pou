package com.google.crypto.tink.internal;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class RegistryConfiguration extends InternalConfiguration {
    public static final RegistryConfiguration a = new RegistryConfiguration();

    private RegistryConfiguration() {
    }

    public static RegistryConfiguration c() {
        return a;
    }

    @Override // com.google.crypto.tink.internal.InternalConfiguration
    public Object b(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, Class cls) {
        return MutablePrimitiveRegistry.b().e(keysetHandleInterface, monitoringAnnotations, cls);
    }
}
