package com.google.android.datatransport.runtime.synchronization;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface SynchronizationGuard {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface CriticalSection<T> {
        Object k();
    }

    Object b(CriticalSection criticalSection);
}
