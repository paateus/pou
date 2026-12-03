package defpackage;

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class wu2 {
    public static final String a = cu2.e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");
    public static final long b = eu2.f("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);
    public static final int c = eu2.e("kotlinx.coroutines.scheduler.core.pool.size", h02.c(cu2.a(), 2), 1, 0, 8, null);
    public static final int d = eu2.e("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
    public static final long e = TimeUnit.SECONDS.toNanos(eu2.f("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));
    public static y62 f = wi1.a;

    public static final nu2 b(Runnable runnable, long j, boolean z) {
        return new qu2(runnable, j, z);
    }

    public static final String c(boolean z) {
        return z ? "Blocking" : "Non-blocking";
    }
}
