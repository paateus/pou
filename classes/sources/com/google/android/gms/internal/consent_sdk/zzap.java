package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzap implements zzth {
    public final zztk a;
    public final zztk b;
    public final zztk c;

    public zzap(zztk zztkVar, zztk zztkVar2, zztk zztkVar3, zztk zztkVar4) {
        this.a = zztkVar;
        this.b = zztkVar2;
        this.c = zztkVar3;
    }

    public static zzap b(zztk zztkVar, zztk zztkVar2, zztk zztkVar3, zztk zztkVar4) {
        return new zzap(zztkVar, zztkVar2, zztkVar3, zztkVar4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final zzao l() {
        return new zzao((Application) this.a.l(), (zzaq) this.b.l(), (zzl) this.c.l(), zzax.a());
    }
}
