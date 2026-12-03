package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzdf extends zzdh {
    public static zzdk a(Object obj) {
        return new zzdi(obj);
    }

    public static zzdk b(zzdk zzdkVar, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return zzdkVar.isDone() ? zzdkVar : zzdp.x(zzdkVar, 28500L, timeUnit, scheduledExecutorService);
    }

    public static void c(zzdk zzdkVar, zzdd zzddVar, Executor executor) {
        zzdkVar.N0(new zzde(zzdkVar, zzddVar), executor);
    }
}
