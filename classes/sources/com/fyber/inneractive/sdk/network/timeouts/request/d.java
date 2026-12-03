package com.fyber.inneractive.sdk.network.timeouts.request;

import com.fyber.inneractive.sdk.config.global.features.k;
import com.google.android.gms.ads.AdSize;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d extends a {
    public d(String str, k kVar, String str2) {
        super(str, kVar, str2);
    }

    @Override // com.fyber.inneractive.sdk.network.timeouts.request.a
    public final int a(k kVar) {
        String str = this.l;
        kVar.getClass();
        String strA = k.a("timeout", "threshold", k.e(str));
        Integer numA = kVar.a(k.a("timeout", "threshold", "all_mediators"));
        int iIntValue = numA != null ? numA.intValue() : AdSize.MEDIUM_RECTANGLE_WIDTH;
        Integer numA2 = kVar.a(strA);
        return numA2 != null ? numA2.intValue() : iIntValue;
    }

    @Override // com.fyber.inneractive.sdk.network.timeouts.request.a
    public final int b(k kVar, String str) {
        String str2 = this.l;
        kVar.getClass();
        String strA = k.a(str, "min", "rat", k.e(str2));
        "read".equalsIgnoreCase(str);
        Integer numA = kVar.a(k.a(str, "min", "rat", "all_mediators"));
        int iIntValue = numA != null ? numA.intValue() : 5000;
        Integer numA2 = kVar.a(strA);
        return numA2 != null ? numA2.intValue() : iIntValue;
    }

    @Override // com.fyber.inneractive.sdk.network.timeouts.request.a
    public final int c(k kVar, String str) {
        String str2 = this.l;
        kVar.getClass();
        String strA = k.a(str, "rat", "perc", k.e(str2));
        String strA2 = k.a(str, "rat", "perc", "all_mediators");
        int iIntValue = "read".equalsIgnoreCase(str) ? 15 : 10;
        Integer numA = kVar.a(strA2);
        if (numA != null) {
            iIntValue = numA.intValue();
        }
        Integer numA2 = kVar.a(strA);
        return numA2 != null ? numA2.intValue() : iIntValue;
    }

    @Override // com.fyber.inneractive.sdk.network.timeouts.request.a
    public final int a(k kVar, String str) {
        return kVar.c(str, this.l);
    }
}
