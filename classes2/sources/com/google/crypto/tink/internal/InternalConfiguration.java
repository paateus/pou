package com.google.crypto.tink.internal;

import com.google.crypto.tink.Configuration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class InternalConfiguration extends Configuration {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class InternalConfigurationImpl extends InternalConfiguration {
        public final PrimitiveRegistry a;

        public InternalConfigurationImpl(PrimitiveRegistry primitiveRegistry) {
            this.a = primitiveRegistry;
        }

        @Override // com.google.crypto.tink.internal.InternalConfiguration
        public Object b(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, Class cls) {
            return this.a.h(keysetHandleInterface, monitoringAnnotations, cls);
        }
    }

    public static InternalConfiguration a(PrimitiveRegistry primitiveRegistry) {
        return new InternalConfigurationImpl(primitiveRegistry);
    }

    public abstract Object b(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, Class cls);
}
