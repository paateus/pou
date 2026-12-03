package com.google.android.gms.internal.play_billing;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzld extends zzgp implements zzhs {
    private static final zzld zzb;
    private int zzd;
    private int zze;

    static {
        zzld zzldVar = new zzld();
        zzb = zzldVar;
        zzgp.g(zzld.class, zzldVar);
    }

    private zzld() {
    }

    public static zzla E() {
        return (zzla) zzb.t();
    }

    public static /* synthetic */ void G(zzld zzldVar, int i) {
        zzldVar.zze = i - 1;
        zzldVar.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    public final Object n(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgp.C(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u180c\u0000", new Object[]{"zzd", "zze", zzlb.a});
        }
        if (i2 == 3) {
            return new zzld();
        }
        zzlc zzlcVar = null;
        if (i2 == 4) {
            return new zzla(zzlcVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
