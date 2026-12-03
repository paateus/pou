package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzce implements zzth {
    public final zztk a;
    public final zztk b;
    public final zztk c;
    public final zztk d;
    public final zztk e;
    public final zztk f;

    public zzce(zztk zztkVar, zztk zztkVar2, zztk zztkVar3, zztk zztkVar4, zztk zztkVar5, zztk zztkVar6, zztk zztkVar7, zztk zztkVar8) {
        this.a = zztkVar;
        this.b = zztkVar2;
        this.c = zztkVar5;
        this.d = zztkVar6;
        this.e = zztkVar7;
        this.f = zztkVar8;
    }

    public static zzce b(zztk zztkVar, zztk zztkVar2, zztk zztkVar3, zztk zztkVar4, zztk zztkVar5, zztk zztkVar6, zztk zztkVar7, zztk zztkVar8) {
        return new zzce(zztkVar, zztkVar2, zztkVar3, zztkVar4, zztkVar5, zztkVar6, zztkVar7, zztkVar8);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final zzcd l() {
        return new zzcd((Application) this.a.l(), (zzbz) this.b.l(), zzav.a(), zzax.a(), (zze) this.c.l(), ((zzap) this.d).l(), (zzbe) this.e.l(), (zzaq) this.f.l());
    }
}
