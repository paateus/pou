package com.google.android.gms.internal.appset;

import com.google.android.gms.common.util.DefaultClock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzj implements Runnable {
    public final /* synthetic */ zzl a;

    public /* synthetic */ zzj(zzl zzlVar, zzi zziVar) {
        this.a = zzlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jB = this.a.b();
        if (jB == -1 || DefaultClock.b().a() <= jB) {
            return;
        }
        zzl.f(this.a.a);
    }
}
