package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class MutablePrimitiveRegistry {
    public static MutablePrimitiveRegistry b = new MutablePrimitiveRegistry();
    public final AtomicReference a = new AtomicReference(PrimitiveRegistry.d().e());

    public static MutablePrimitiveRegistry b() {
        return b;
    }

    public Object a(Key key, Class cls) {
        return ((PrimitiveRegistry) this.a.get()).f(key, cls);
    }

    public synchronized void c(PrimitiveConstructor primitiveConstructor) {
        this.a.set(PrimitiveRegistry.e((PrimitiveRegistry) this.a.get()).f(primitiveConstructor).e());
    }

    public synchronized void d(PrimitiveWrapper primitiveWrapper) {
        this.a.set(PrimitiveRegistry.e((PrimitiveRegistry) this.a.get()).g(primitiveWrapper).e());
    }

    public Object e(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, Class cls) {
        return ((PrimitiveRegistry) this.a.get()).h(keysetHandleInterface, monitoringAnnotations, cls);
    }
}
