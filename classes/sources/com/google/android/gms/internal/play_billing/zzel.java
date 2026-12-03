package com.google.android.gms.internal.play_billing;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzel extends zzgp implements zzhs {
    private static final zzel zzb;
    private int zzd;
    private zzev zze;
    private zzev zzf;
    private int zzg;

    static {
        zzel zzelVar = new zzel();
        zzb = zzelVar;
        zzgp.g(zzel.class, zzelVar);
    }

    private zzel() {
    }

    public static zzek E() {
        return (zzek) zzb.t();
    }

    public static /* synthetic */ void G(zzel zzelVar, zzev zzevVar) {
        zzevVar.getClass();
        zzelVar.zze = zzevVar;
        zzelVar.zzd |= 1;
    }

    public static /* synthetic */ void H(zzel zzelVar, zzev zzevVar) {
        zzevVar.getClass();
        zzelVar.zzf = zzevVar;
        zzelVar.zzd |= 2;
    }

    public static /* synthetic */ void I(zzel zzelVar, int i) {
        zzelVar.zzg = i - 1;
        zzelVar.zzd |= 4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    public final Object n(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgp.C(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1009\u0001\u0003\u180c\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", zzey.a()});
        }
        if (i2 == 3) {
            return new zzel();
        }
        zzeo zzeoVar = null;
        if (i2 == 4) {
            return new zzek(zzeoVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
