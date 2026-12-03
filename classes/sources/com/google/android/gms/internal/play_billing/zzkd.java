package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzkd extends zzgp implements zzhs {
    private static final zzkd zzb;
    private int zzd;
    private int zzf;
    private zzju zzi;
    private boolean zzj;
    private boolean zzk;
    private zzld zzl;
    private String zze = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private zzgt zzg = zzgp.z();
    private zzgu zzh = zzgp.A();

    static {
        zzkd zzkdVar = new zzkd();
        zzb = zzkdVar;
        zzgp.g(zzkd.class, zzkdVar);
    }

    private zzkd() {
    }

    public static zzka E() {
        return (zzka) zzb.t();
    }

    public static /* synthetic */ void G(zzkd zzkdVar, zzjz zzjzVar) {
        zzjzVar.getClass();
        zzgt zzgtVar = zzkdVar.zzg;
        if (!zzgtVar.m()) {
            int size = zzgtVar.size();
            zzkdVar.zzg = zzgtVar.j(size + size);
        }
        zzkdVar.zzg.p(zzjzVar.zza());
    }

    public static /* synthetic */ void H(zzkd zzkdVar, zzju zzjuVar) {
        zzjuVar.getClass();
        zzkdVar.zzi = zzjuVar;
        zzkdVar.zzd |= 4;
    }

    public static /* synthetic */ void I(zzkd zzkdVar, String str) {
        zzkdVar.zzd |= 1;
        zzkdVar.zze = "ProxyBillingBroadcastReceiver";
    }

    public static /* synthetic */ void J(zzkd zzkdVar, zzld zzldVar) {
        zzldVar.getClass();
        zzkdVar.zzl = zzldVar;
        zzkdVar.zzd |= 32;
    }

    public static /* synthetic */ void K(zzkd zzkdVar, int i) {
        zzkdVar.zzf = i - 1;
        zzkdVar.zzd |= 2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    public final Object n(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgp.C(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001\u1008\u0000\u0002\u180c\u0001\u0003\u082c\u0004\u001b\u0005\u1009\u0002\u0006\u1007\u0003\u0007\u1007\u0004\b\u1009\u0005", new Object[]{"zzd", "zze", "zzf", zzkb.a, "zzg", zzjy.a, "zzh", zzkz.class, "zzi", "zzj", "zzk", "zzl"});
        }
        if (i2 == 3) {
            return new zzkd();
        }
        zzkc zzkcVar = null;
        if (i2 == 4) {
            return new zzka(zzkcVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
