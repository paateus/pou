package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzb implements Runnable {
    public final /* synthetic */ LifecycleCallback a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zzc c;

    public zzb(zzc zzcVar, LifecycleCallback lifecycleCallback, String str) {
        this.a = lifecycleCallback;
        this.b = str;
        Objects.requireNonNull(zzcVar);
        this.c = zzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        zzc zzcVar = this.c;
        if (zzcVar.k() > 0) {
            LifecycleCallback lifecycleCallback = this.a;
            if (zzcVar.l() != null) {
                bundle = zzcVar.l().getBundle(this.b);
            } else {
                bundle = null;
            }
            lifecycleCallback.f(bundle);
        }
        if (zzcVar.k() >= 2) {
            this.a.j();
        }
        if (zzcVar.k() >= 3) {
            this.a.h();
        }
        if (zzcVar.k() >= 4) {
            this.a.k();
        }
        if (zzcVar.k() >= 5) {
            this.a.g();
        }
    }
}
