package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzdm implements Runnable {
    public zzdp a;

    public zzdm(zzdp zzdpVar) {
        this.a = zzdpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzdk zzdkVar;
        zzdp zzdpVar = this.a;
        if (zzdpVar == null || (zzdkVar = zzdpVar.h) == null) {
            return;
        }
        this.a = null;
        if (zzdkVar.isDone()) {
            zzdpVar.q(zzdkVar);
            return;
        }
        try {
            ScheduledFuture scheduledFuture = zzdpVar.i;
            zzdpVar.i = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                } catch (Throwable th) {
                    zzdpVar.p(new zzdn(str, null));
                    throw th;
                }
            }
            zzdpVar.p(new zzdn(str + ": " + zzdkVar.toString(), null));
        } finally {
            zzdkVar.cancel(true);
        }
    }
}
