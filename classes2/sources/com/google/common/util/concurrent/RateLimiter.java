package com.google.common.util.concurrent;

import com.google.common.base.Stopwatch;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes2.dex */
public abstract class RateLimiter {
    public volatile Object a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class SleepingStopwatch {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: com.google.common.util.concurrent.RateLimiter$SleepingStopwatch$1, reason: invalid class name */
        class AnonymousClass1 extends SleepingStopwatch {
            public final Stopwatch a = Stopwatch.c();
        }
    }

    public abstract double a();

    public final double b() {
        double dA;
        synchronized (c()) {
            dA = a();
        }
        return dA;
    }

    public final Object c() {
        Object obj;
        Object obj2 = this.a;
        if (obj2 != null) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.a;
                if (obj == null) {
                    obj = new Object();
                    this.a = obj;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public String toString() {
        return String.format(Locale.ROOT, "RateLimiter[stableRate=%3.1fqps]", Double.valueOf(b()));
    }
}
