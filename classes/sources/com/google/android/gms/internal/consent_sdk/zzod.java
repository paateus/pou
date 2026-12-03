package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzod extends zzqm implements zzrr {
    private static final zzod zzb;
    private int zzd;
    private zzqr zze = zzqm.t();
    private zzsn zzf;

    static {
        zzod zzodVar = new zzod();
        zzb = zzodVar;
        zzqm.y(zzod.class, zzodVar);
    }

    private zzod() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    public final Object i(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzqm.v(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u1009\u0000", new Object[]{"zzd", "zze", zzoa.class, "zzf"});
        }
        if (i2 == 3) {
            return new zzod();
        }
        zzog zzogVar = null;
        if (i2 == 4) {
            return new zzny(zzogVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
