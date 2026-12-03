package com.google.android.gms.internal.consent_sdk;

import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzrj {
    public final zzri a;

    public zzrj(zzsz zzszVar, Object obj, zzsz zzszVar2, Object obj2) {
        this.a = new zzri(zzszVar, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, zzszVar2, obj2);
    }

    public static int b(zzri zzriVar, Object obj, Object obj2) {
        return zzqf.a(zzriVar.a, 1, obj) + zzqf.a(zzriVar.b, 2, obj2);
    }

    public static zzrj d(zzsz zzszVar, Object obj, zzsz zzszVar2, Object obj2) {
        return new zzrj(zzszVar, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, zzszVar2, obj2);
    }

    public final int a(int i, Object obj, Object obj2) {
        zzri zzriVar = this.a;
        int iD = zzpv.d(i << 3);
        int iB = b(zzriVar, obj, obj2);
        return iD + zzpv.d(iB) + iB;
    }

    public final zzri c() {
        return this.a;
    }
}
