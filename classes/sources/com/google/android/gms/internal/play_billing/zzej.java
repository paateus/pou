package com.google.android.gms.internal.play_billing;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzej extends zzgp implements zzhs {
    private static final zzej zzb;
    private int zzd;
    private int zze;
    private zzdu zzf;

    static {
        zzej zzejVar = new zzej();
        zzb = zzejVar;
        zzgp.g(zzej.class, zzejVar);
    }

    private zzej() {
    }

    public static zzej G(byte[] bArr) {
        return (zzej) zzgp.y(zzb, bArr);
    }

    public final zzdu E() {
        zzdu zzduVar = this.zzf;
        return zzduVar == null ? zzdu.F() : zzduVar;
    }

    public final boolean H() {
        return (this.zzd & 2) != 0;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    public final Object n(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgp.C(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u100c\u0000\u0002\u1009\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzej();
        }
        zzei zzeiVar = null;
        if (i2 == 4) {
            return new zzeh(zzeiVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
