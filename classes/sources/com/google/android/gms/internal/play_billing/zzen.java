package com.google.android.gms.internal.play_billing;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzen extends zzgp implements zzhs {
    private static final zzen zzb;
    private zzgu zzd = zzgp.A();

    static {
        zzen zzenVar = new zzen();
        zzb = zzenVar;
        zzgp.g(zzen.class, zzenVar);
    }

    private zzen() {
    }

    public static zzem E() {
        return (zzem) zzb.t();
    }

    public static /* synthetic */ void G(zzen zzenVar, Iterable iterable) {
        zzgu zzguVar = zzenVar.zzd;
        if (!zzguVar.m()) {
            int size = zzguVar.size();
            zzenVar.zzd = zzguVar.j(size + size);
        }
        zzfa.e(iterable, zzenVar.zzd);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    public final Object n(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgp.C(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", zzel.class});
        }
        if (i2 == 3) {
            return new zzen();
        }
        zzeo zzeoVar = null;
        if (i2 == 4) {
            return new zzem(zzeoVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
