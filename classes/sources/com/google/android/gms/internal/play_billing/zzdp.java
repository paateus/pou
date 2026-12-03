package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzcu;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzdp extends zzdb {
    public zzdk h;
    public ScheduledFuture i;

    public zzdp(zzdk zzdkVar) {
        this.h = zzdkVar;
    }

    public static zzdk x(zzdk zzdkVar, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        zzdp zzdpVar = new zzdp(zzdkVar);
        zzdm zzdmVar = new zzdm(zzdpVar);
        zzdpVar.i = scheduledExecutorService.schedule(zzdmVar, 28500L, timeUnit);
        zzdkVar.N0(zzdmVar, zzda.INSTANCE);
        return zzdpVar;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcu
    public final String l() {
        zzdk zzdkVar = this.h;
        ScheduledFuture scheduledFuture = this.i;
        if (zzdkVar == null) {
            return null;
        }
        String str = "inputFuture=[" + zzdkVar.toString() + "]";
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return str + ", remaining delay=[" + delay + " ms]";
            }
        }
        return str;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcu
    public final void n() {
        zzdk zzdkVar = this.h;
        if ((this.a instanceof zzcu.zza) & (zzdkVar != null)) {
            Object obj = this.a;
            zzdkVar.cancel((obj instanceof zzcu.zza) && ((zzcu.zza) obj).a);
        }
        ScheduledFuture scheduledFuture = this.i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.h = null;
        this.i = null;
    }
}
