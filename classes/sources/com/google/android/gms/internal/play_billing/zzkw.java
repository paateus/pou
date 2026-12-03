package com.google.android.gms.internal.play_billing;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzkw extends zzgp implements zzhs {
    private static final zzkw zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private zzkg zzg;
    private zzkj zzh;

    static {
        zzkw zzkwVar = new zzkw();
        zzb = zzkwVar;
        zzgp.g(zzkw.class, zzkwVar);
    }

    private zzkw() {
    }

    public static /* synthetic */ void E(zzkw zzkwVar, zzlg zzlgVar) {
        zzlgVar.getClass();
        zzkwVar.zzf = zzlgVar;
        zzkwVar.zze = 8;
    }

    public static /* synthetic */ void F(zzkw zzkwVar, zzlk zzlkVar) {
        zzkwVar.zzf = zzlkVar;
        zzkwVar.zze = 4;
    }

    public static zzku G() {
        return (zzku) zzb.t();
    }

    public static /* synthetic */ void I(zzkw zzkwVar, zzjl zzjlVar) {
        zzkwVar.zzf = zzjlVar;
        zzkwVar.zze = 2;
    }

    public static /* synthetic */ void J(zzkw zzkwVar, zzjp zzjpVar) {
        zzkwVar.zzf = zzjpVar;
        zzkwVar.zze = 3;
    }

    public static /* synthetic */ void K(zzkw zzkwVar, zzjx zzjxVar) {
        zzjxVar.getClass();
        zzkwVar.zzf = zzjxVar;
        zzkwVar.zze = 7;
    }

    public static /* synthetic */ void L(zzkw zzkwVar, zzkd zzkdVar) {
        zzkdVar.getClass();
        zzkwVar.zzf = zzkdVar;
        zzkwVar.zze = 5;
    }

    public static /* synthetic */ void M(zzkw zzkwVar, zzkg zzkgVar) {
        zzkgVar.getClass();
        zzkwVar.zzg = zzkgVar;
        zzkwVar.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    public final Object n(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgp.C(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u1009\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006\u1009\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", zzjl.class, zzjp.class, zzlk.class, zzkd.class, "zzh", zzjx.class, zzlg.class});
        }
        if (i2 == 3) {
            return new zzkw();
        }
        zzkv zzkvVar = null;
        if (i2 == 4) {
            return new zzku(zzkvVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
