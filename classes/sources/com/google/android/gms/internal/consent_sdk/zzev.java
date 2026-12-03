package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzev extends zzqm implements zzrr {
    private static final zzev zzb;

    static {
        zzev zzevVar = new zzev();
        zzb = zzevVar;
        zzqm.y(zzev.class, zzevVar);
    }

    private zzev() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    public final Object i(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        zzez zzezVar = null;
        if (i2 == 2) {
            return zzqm.v(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new zzev();
        }
        if (i2 == 4) {
            return new zzeu(zzezVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
