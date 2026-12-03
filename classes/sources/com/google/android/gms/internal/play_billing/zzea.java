package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzea extends zzgp implements zzhs {
    private static final zzea zzb;
    private int zzd;
    private String zze = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzf = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        zzea zzeaVar = new zzea();
        zzb = zzeaVar;
        zzgp.g(zzea.class, zzeaVar);
    }

    private zzea() {
    }

    public static zzea F(byte[] bArr) {
        return (zzea) zzgp.y(zzb, bArr);
    }

    public final String G() {
        return this.zze;
    }

    public final String H() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    public final Object n(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgp.C(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1008\u0000\u0002\u1008\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzea();
        }
        zzdz zzdzVar = null;
        if (i2 == 4) {
            return new zzdy(zzdzVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
