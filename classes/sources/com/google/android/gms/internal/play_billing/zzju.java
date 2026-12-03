package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzju extends zzgp implements zzhs {
    private static final zzju zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private int zzj;
    private String zzf = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzh = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        zzju zzjuVar = new zzju();
        zzb = zzjuVar;
        zzgp.g(zzju.class, zzjuVar);
    }

    private zzju() {
    }

    public static /* synthetic */ void E(zzju zzjuVar, int i) {
        zzjuVar.zzd |= 1;
        zzjuVar.zze = i;
    }

    public static zzjq F() {
        return (zzjq) zzb.t();
    }

    public static /* synthetic */ void H(zzju zzjuVar, String str) {
        zzjuVar.zzd |= 8;
        zzjuVar.zzh = str;
    }

    public static /* synthetic */ void I(zzju zzjuVar, String str) {
        str.getClass();
        zzjuVar.zzd |= 2;
        zzjuVar.zzf = str;
    }

    public static /* synthetic */ void J(zzju zzjuVar, int i) {
        zzjuVar.zzd |= 32;
        zzjuVar.zzj = i;
    }

    public static /* synthetic */ void K(zzju zzjuVar, int i) {
        zzjuVar.zzd |= 16;
        zzjuVar.zzi = i;
    }

    public static /* synthetic */ void L(zzju zzjuVar, zzjs zzjsVar) {
        zzjuVar.zzg = zzjsVar.zza();
        zzjuVar.zzd |= 4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    public final Object n(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgp.C(zzb, "\u0004\u0006\u0000\u0001\u0001\b\u0006\u0000\u0000\u0000\u0001\u1004\u0000\u0002\u1008\u0001\u0004\u180c\u0002\u0005\u1008\u0003\u0007\u1004\u0004\b\u1004\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", zzjr.a, "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new zzju();
        }
        zzjt zzjtVar = null;
        if (i2 == 4) {
            return new zzjq(zzjtVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
