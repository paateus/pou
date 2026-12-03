package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzcs implements zzth {
    public final zztk a;
    public final zztk b;
    public final zztk c;

    public zzcs(zztk zztkVar, zztk zztkVar2, zztk zztkVar3, zztk zztkVar4, zztk zztkVar5) {
        this.a = zztkVar;
        this.b = zztkVar2;
        this.c = zztkVar4;
    }

    public static zzcs a(zztk zztkVar, zztk zztkVar2, zztk zztkVar3, zztk zztkVar4, zztk zztkVar5) {
        return new zzcs(zztkVar, zztkVar2, zztkVar3, zztkVar4, zztkVar5);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm
    public final /* bridge */ /* synthetic */ Object l() {
        return new zzcr((zzad) this.a.l(), (Application) this.b.l(), zzax.a(), (zzco) this.c.l(), Boolean.FALSE.booleanValue());
    }
}
