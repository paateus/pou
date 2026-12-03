package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzfo extends zzqm implements zzrr {
    private static final zzfo zzb;
    private int zzd;
    private zzfm zze;
    private zzlj zzf;
    private int zzg;

    static {
        zzfo zzfoVar = new zzfo();
        zzb = zzfoVar;
        zzqm.y(zzfo.class, zzfoVar);
    }

    private zzfo() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    public final Object i(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzqm.v(zzb, "\u0004\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001\u1009\u0000\u0003\u180c\u0002\u0004\u1009\u0001", new Object[]{"zzd", "zze", "zzg", zzig.a, "zzf"});
        }
        if (i2 == 3) {
            return new zzfo();
        }
        zzfn zzfnVar = null;
        if (i2 == 4) {
            return new zzfi(zzfnVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
