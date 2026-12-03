package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzca implements zzth {
    public final zztk a;

    public zzca(zztk zztkVar) {
        this.a = zztkVar;
    }

    public static zzca a(zztk zztkVar) {
        return new zzca(zztkVar);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm
    public final /* bridge */ /* synthetic */ Object l() {
        return new zzbz((Application) this.a.l());
    }
}
