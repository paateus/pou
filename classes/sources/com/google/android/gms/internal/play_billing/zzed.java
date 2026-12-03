package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzed extends zzgp implements zzhs {
    private static final zzed zzb;
    private int zzd;
    private String zze = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        zzed zzedVar = new zzed();
        zzb = zzedVar;
        zzgp.g(zzed.class, zzedVar);
    }

    private zzed() {
    }

    public static zzed F(byte[] bArr) {
        return (zzed) zzgp.y(zzb, bArr);
    }

    public final String G() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    public final Object n(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgp.C(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u1008\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzed();
        }
        zzec zzecVar = null;
        if (i2 == 4) {
            return new zzeb(zzecVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
