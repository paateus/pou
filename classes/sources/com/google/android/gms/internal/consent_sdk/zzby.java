package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzby implements zzth {
    public final zztk a;
    public final zztk b;

    public zzby(zztk zztkVar, zztk zztkVar2, zztk zztkVar3) {
        this.a = zztkVar;
        this.b = zztkVar3;
    }

    public static zzby b(zztk zztkVar, zztk zztkVar2, zztk zztkVar3) {
        return new zzby(zztkVar, zztkVar2, zztkVar3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final zzbx l() {
        return new zzbx((zzbz) this.a.l(), zzav.a(), ((zzce) this.b).l());
    }
}
