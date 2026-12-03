package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzmi extends zzqm implements zzrr {
    private static final zzmi zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;

    static {
        zzmi zzmiVar = new zzmi();
        zzb = zzmiVar;
        zzqm.y(zzmi.class, zzmiVar);
    }

    private zzmi() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    public final Object i(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzqm.v(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u180c\u0000\u0002\u180c\u0001\u0003\u1007\u0002\u0004\u1007\u0003", new Object[]{"zzd", "zze", zzmh.a, "zzf", zzmj.a, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzmi();
        }
        zzmw zzmwVar = null;
        if (i2 == 4) {
            return new zzmg(zzmwVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
