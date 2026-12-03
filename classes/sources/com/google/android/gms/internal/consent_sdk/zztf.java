package com.google.android.gms.internal.consent_sdk;

import defpackage.zr3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zztf implements zzth {
    public zztk a;

    public static void a(zztk zztkVar, zztk zztkVar2) {
        zztf zztfVar = (zztf) zztkVar;
        if (zztfVar.a == null) {
            zztfVar.a = zztkVar2;
        } else {
            zr3.a();
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm
    public final Object l() {
        zztk zztkVar = this.a;
        if (zztkVar != null) {
            return zztkVar.l();
        }
        zr3.a();
        return null;
    }
}
