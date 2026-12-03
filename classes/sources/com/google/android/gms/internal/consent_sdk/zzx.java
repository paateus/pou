package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzx implements zzth {
    public final zztk a;
    public final zztk b;
    public final zztk c;
    public final zztk d;
    public final zztk e;
    public final zztk f;
    public final zztk g;
    public final zztk h;

    public zzx(zztk zztkVar, zztk zztkVar2, zztk zztkVar3, zztk zztkVar4, zztk zztkVar5, zztk zztkVar6, zztk zztkVar7, zztk zztkVar8, zztk zztkVar9, zztk zztkVar10) {
        this.a = zztkVar;
        this.b = zztkVar2;
        this.c = zztkVar5;
        this.d = zztkVar6;
        this.e = zztkVar7;
        this.f = zztkVar8;
        this.g = zztkVar9;
        this.h = zztkVar10;
    }

    public static zzx b(zztk zztkVar, zztk zztkVar2, zztk zztkVar3, zztk zztkVar4, zztk zztkVar5, zztk zztkVar6, zztk zztkVar7, zztk zztkVar8, zztk zztkVar9, zztk zztkVar10) {
        return new zzx(zztkVar, zztkVar2, zztkVar3, zztkVar4, zztkVar5, zztkVar6, zztkVar7, zztkVar8, zztkVar9, zztkVar10);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final zzw l() {
        return new zzw((Application) this.a.l(), (zzad) this.b.l(), zzav.a(), zzax.a(), (zzaq) this.c.l(), (zzbq) this.d.l(), ((zzq) this.e).l(), ((zzac) this.f).l(), (zze) this.g.l(), (zzcr) this.h.l());
    }
}
