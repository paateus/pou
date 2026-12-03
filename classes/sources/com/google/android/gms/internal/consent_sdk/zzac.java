package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzac implements zzth {
    public final zztk a;
    public final zztk b;
    public final zztk c;
    public final zztk d;

    public zzac(zztk zztkVar, zztk zztkVar2, zztk zztkVar3, zztk zztkVar4) {
        this.a = zztkVar;
        this.b = zztkVar2;
        this.c = zztkVar3;
        this.d = zztkVar4;
    }

    public static zzac b(zztk zztkVar, zztk zztkVar2, zztk zztkVar3, zztk zztkVar4) {
        return new zzac(zztkVar, zztkVar2, zztkVar3, zztkVar4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final zzz l() {
        return new zzz((zze) this.a.l(), ((zzap) this.b).l(), (zzaq) this.c.l(), (zzcr) this.d.l());
    }
}
