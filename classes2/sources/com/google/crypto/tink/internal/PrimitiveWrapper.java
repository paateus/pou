package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.KeysetHandleInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface PrimitiveWrapper<B, P> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface PrimitiveFactory<B> {
        Object a(KeysetHandleInterface.Entry entry);
    }

    Class a();

    Class b();

    Object c(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, PrimitiveFactory primitiveFactory);
}
