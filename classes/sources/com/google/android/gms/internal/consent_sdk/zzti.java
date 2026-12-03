package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzti implements zzth {
    public final Object a;

    public zzti(Object obj) {
        this.a = obj;
    }

    public static zzth a(Object obj) {
        if (obj != null) {
            return new zzti(obj);
        }
        vo.a("instance cannot be null");
        return null;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm
    public final Object l() {
        return this.a;
    }
}
