package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzm implements zzth {
    public final zztk a;
    public final zztk b;

    public zzm(zztk zztkVar, zztk zztkVar2) {
        this.a = zztkVar;
        this.b = zztkVar2;
    }

    public static zzm a(zztk zztkVar, zztk zztkVar2) {
        return new zzm(zztkVar, zztkVar2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm
    public final /* bridge */ /* synthetic */ Object l() {
        return new zzl((Application) this.a.l(), (zzam) this.b.l());
    }
}
