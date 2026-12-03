package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzoo extends zzqm implements zzrr {
    private static final zzoo zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private zzqq zzg = zzqm.s();

    static {
        zzoo zzooVar = new zzoo();
        zzb = zzooVar;
        zzqm.y(zzoo.class, zzooVar);
    }

    private zzoo() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    public final Object i(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            zzqp zzqpVar = zzom.a;
            return zzqm.v(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u1004\u0000\u0002\u082c\u0003\u180c\u0001", new Object[]{"zzd", "zze", "zzg", zzqpVar, "zzf", zzqpVar});
        }
        if (i2 == 3) {
            return new zzoo();
        }
        zzon zzonVar = null;
        if (i2 == 4) {
            return new zzol(zzonVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
