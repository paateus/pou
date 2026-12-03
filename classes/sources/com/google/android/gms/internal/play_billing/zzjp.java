package com.google.android.gms.internal.play_billing;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzjp extends zzgp implements zzhs {
    private static final zzjp zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        zzjp zzjpVar = new zzjp();
        zzb = zzjpVar;
        zzgp.g(zzjp.class, zzjpVar);
    }

    private zzjp() {
    }

    public static /* synthetic */ void E(zzjp zzjpVar, int i) {
        zzjpVar.zzg = i - 1;
        zzjpVar.zzd |= 1;
    }

    public static zzjn F() {
        return (zzjn) zzb.t();
    }

    public static /* synthetic */ void I(zzjp zzjpVar, zzjz zzjzVar) {
        zzjpVar.zzh = zzjzVar.zza();
        zzjpVar.zzd |= 2;
    }

    public static /* synthetic */ void J(zzjp zzjpVar, zzkn zzknVar) {
        zzknVar.getClass();
        zzjpVar.zzf = zzknVar;
        zzjpVar.zze = 2;
    }

    public static /* synthetic */ void K(zzjp zzjpVar, zzkt zzktVar) {
        zzktVar.getClass();
        zzjpVar.zzf = zzktVar;
        zzjpVar.zze = 4;
    }

    public static /* synthetic */ void L(zzjp zzjpVar, zzln zzlnVar) {
        zzlnVar.getClass();
        zzjpVar.zzf = zzlnVar;
        zzjpVar.zze = 3;
    }

    public final zzkt H() {
        return this.zze == 4 ? (zzkt) this.zzf : zzkt.F();
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    public final Object n(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgp.C(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u180c\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005\u180c\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", zzjm.a, zzkn.class, zzln.class, zzkt.class, "zzh", zzjy.a});
        }
        if (i2 == 3) {
            return new zzjp();
        }
        zzjo zzjoVar = null;
        if (i2 == 4) {
            return new zzjn(zzjoVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
