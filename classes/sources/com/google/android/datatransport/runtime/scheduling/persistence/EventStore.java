package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import java.io.Closeable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface EventStore extends Closeable {
    long A0(TransportContext transportContext);

    boolean D0(TransportContext transportContext);

    Iterable F(TransportContext transportContext);

    void G0(Iterable iterable);

    void J(TransportContext transportContext, long j);

    Iterable P();

    int r();

    void v(Iterable iterable);

    PersistedEvent x0(TransportContext transportContext, EventInternal eventInternal);
}
