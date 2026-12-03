package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzgb extends zzqm implements zzrr {
    private static final zzgb zzb;
    private int zzd;
    private zzgj zze;
    private boolean zzf;

    static {
        zzgb zzgbVar = new zzgb();
        zzb = zzgbVar;
        zzqm.y(zzgb.class, zzgbVar);
    }

    private zzgb() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    public final Object i(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzqm.v(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1007\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzgb();
        }
        zzgf zzgfVar = null;
        if (i2 == 4) {
            return new zzga(zzgfVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
