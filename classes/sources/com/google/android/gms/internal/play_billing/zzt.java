package com.google.android.gms.internal.play_billing;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzt implements zzdk {
    public final WeakReference a;
    public final zzo b = new zzs(this);

    public zzt(zzp zzpVar) {
        this.a = new WeakReference(zzpVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzdk
    public final void N0(Runnable runnable, Executor executor) {
        this.b.N0(runnable, executor);
    }

    public final boolean a(Object obj) {
        return this.b.c(obj);
    }

    public final boolean b(Throwable th) {
        zzg zzgVar = new zzg(th);
        zzd zzdVar = zzo.f;
        zzo zzoVar = this.b;
        if (!zzdVar.d(zzoVar, null, zzgVar)) {
            return false;
        }
        zzo.b(zzoVar);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        zzp zzpVar = (zzp) this.a.get();
        boolean zCancel = this.b.cancel(z);
        if (!zCancel || zzpVar == null) {
            return zCancel;
        }
        zzpVar.a();
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b.a instanceof zze;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b.isDone();
    }

    public final String toString() {
        return this.b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.b.get(j, timeUnit);
    }
}
