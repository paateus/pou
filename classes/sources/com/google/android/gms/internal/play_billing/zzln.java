package com.google.android.gms.internal.play_billing;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzln extends zzgp implements zzhs {
    private static final zzln zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;

    static {
        zzln zzlnVar = new zzln();
        zzb = zzlnVar;
        zzgp.g(zzln.class, zzlnVar);
    }

    private zzln() {
    }

    public static zzll E() {
        return (zzll) zzb.t();
    }

    public static /* synthetic */ void G(zzln zzlnVar, boolean z) {
        zzlnVar.zzd |= 8;
        zzlnVar.zzh = z;
    }

    public static /* synthetic */ void H(zzln zzlnVar, int i) {
        zzlnVar.zzd |= 16;
        zzlnVar.zzi = i;
    }

    public static /* synthetic */ void I(zzln zzlnVar, long j) {
        zzlnVar.zzd |= 4;
        zzlnVar.zzg = j;
    }

    public static /* synthetic */ void J(zzln zzlnVar, int i) {
        zzlnVar.zzd |= 32;
        zzlnVar.zzj = i;
    }

    public static /* synthetic */ void K(zzln zzlnVar, boolean z) {
        zzlnVar.zzd |= 2;
        zzlnVar.zzf = true;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    public final Object n(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgp.C(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u1004\u0000\u0002\u1007\u0001\u0003\u1002\u0002\u0004\u1007\u0003\u0005\u1004\u0004\u0006\u1004\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new zzln();
        }
        zzlm zzlmVar = null;
        if (i2 == 4) {
            return new zzll(zzlmVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
