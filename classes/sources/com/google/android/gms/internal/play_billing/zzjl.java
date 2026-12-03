package com.google.android.gms.internal.play_billing;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzjl extends zzgp implements zzhs {
    private static final zzjl zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private zzju zzh;
    private int zzi;

    static {
        zzjl zzjlVar = new zzjl();
        zzb = zzjlVar;
        zzgp.g(zzjl.class, zzjlVar);
    }

    private zzjl() {
    }

    public static /* synthetic */ void E(zzjl zzjlVar, zzkt zzktVar) {
        zzktVar.getClass();
        zzjlVar.zzf = zzktVar;
        zzjlVar.zze = 7;
    }

    public static /* synthetic */ void F(zzjl zzjlVar, zzln zzlnVar) {
        zzlnVar.getClass();
        zzjlVar.zzf = zzlnVar;
        zzjlVar.zze = 6;
    }

    public static /* synthetic */ void G(zzjl zzjlVar, int i) {
        zzjlVar.zzg = i - 1;
        zzjlVar.zzd |= 1;
    }

    public static zzjj H() {
        return (zzjj) zzb.t();
    }

    public static zzjl J(byte[] bArr) {
        return (zzjl) zzgp.y(zzb, bArr);
    }

    public static /* synthetic */ void L(zzjl zzjlVar, zzjz zzjzVar) {
        zzjlVar.zzi = zzjzVar.zza();
        zzjlVar.zzd |= 4;
    }

    public static /* synthetic */ void M(zzjl zzjlVar, zzju zzjuVar) {
        zzjuVar.getClass();
        zzjlVar.zzh = zzjuVar;
        zzjlVar.zzd |= 2;
    }

    public static /* synthetic */ void N(zzjl zzjlVar, zzkn zzknVar) {
        zzknVar.getClass();
        zzjlVar.zzf = zzknVar;
        zzjlVar.zze = 4;
    }

    public final zzkt K() {
        return this.zze == 7 ? (zzkt) this.zzf : zzkt.F();
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    public final Object n(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgp.C(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001\u180c\u0000\u0002\u1009\u0001\u0004<\u0000\u0005\u180c\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", zzjm.a, "zzh", zzkn.class, "zzi", zzjy.a, zzln.class, zzkt.class});
        }
        if (i2 == 3) {
            return new zzjl();
        }
        zzjk zzjkVar = null;
        if (i2 == 4) {
            return new zzjj(zzjkVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
