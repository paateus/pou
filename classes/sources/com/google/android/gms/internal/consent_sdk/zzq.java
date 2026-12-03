package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzq implements zzth {
    public final zztk a;
    public final zztk b;

    public zzq(zztk zztkVar, zztk zztkVar2) {
        this.a = zztkVar;
        this.b = zztkVar2;
    }

    public static zzq b(zztk zztkVar, zztk zztkVar2) {
        return new zzq(zztkVar, zztkVar2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final zzn l() {
        return new zzn((Application) this.a.l(), (zzaq) this.b.l());
    }
}
