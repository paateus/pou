package com.google.android.datatransport.runtime.time;

import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class TestClock implements Clock {
    public final AtomicLong a;

    @Override // com.google.android.datatransport.runtime.time.Clock
    public long a() {
        return this.a.get();
    }
}
