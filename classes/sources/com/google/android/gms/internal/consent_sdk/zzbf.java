package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzbf implements zzth {
    public final zztk a;
    public final zztk b;
    public final zztk c;
    public final zztk d;
    public final zztk e;
    public final zztk f;
    public final zztk g;

    public zzbf(zztk zztkVar, zztk zztkVar2, zztk zztkVar3, zztk zztkVar4, zztk zztkVar5, zztk zztkVar6, zztk zztkVar7) {
        this.a = zztkVar;
        this.b = zztkVar2;
        this.c = zztkVar3;
        this.d = zztkVar4;
        this.e = zztkVar5;
        this.f = zztkVar6;
        this.g = zztkVar7;
    }

    public static zzbf a(zztk zztkVar, zztk zztkVar2, zztk zztkVar3, zztk zztkVar4, zztk zztkVar5, zztk zztkVar6, zztk zztkVar7) {
        return new zzbf(zztkVar, zztkVar2, zztkVar3, zztkVar4, zztkVar5, zztkVar6, zztkVar7);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm
    public final /* bridge */ /* synthetic */ Object l() {
        return new zzbe((Application) this.a.l(), (zzad) this.b.l(), (zzbz) this.c.l(), (zzaq) this.d.l(), (zzbs) this.e.l(), this.f, (zzcr) this.g.l());
    }
}
