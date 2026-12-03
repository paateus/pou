package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzkg extends zzgp implements zzhs {
    private static final zzkg zzb;
    private int zzd;
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzs;
    private String zze = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzf = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzg = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzo = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzp = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzq = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzr = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        zzkg zzkgVar = new zzkg();
        zzb = zzkgVar;
        zzgp.g(zzkg.class, zzkgVar);
    }

    private zzkg() {
    }

    public static /* synthetic */ void E(zzkg zzkgVar, long j) {
        zzkgVar.zzd |= 512;
        zzkgVar.zzn = 926300087L;
    }

    public static /* synthetic */ void F(zzkg zzkgVar, String str) {
        str.getClass();
        zzkgVar.zzd |= 4;
        zzkgVar.zzg = str;
    }

    public static /* synthetic */ void G(zzkg zzkgVar, String str) {
        str.getClass();
        zzkgVar.zzd |= 1024;
        zzkgVar.zzo = str;
    }

    public static /* synthetic */ void H(zzkg zzkgVar, String str) {
        str.getClass();
        zzkgVar.zzd |= 8192;
        zzkgVar.zzr = str;
    }

    public static /* synthetic */ void I(zzkg zzkgVar, String str) {
        str.getClass();
        zzkgVar.zzd |= 4096;
        zzkgVar.zzq = str;
    }

    public static /* synthetic */ void J(zzkg zzkgVar, String str) {
        str.getClass();
        zzkgVar.zzd |= 2048;
        zzkgVar.zzp = str;
    }

    public static /* synthetic */ void K(zzkg zzkgVar, int i) {
        zzkgVar.zzd |= 16384;
        zzkgVar.zzs = i;
    }

    public static /* synthetic */ void L(zzkg zzkgVar, boolean z) {
        zzkgVar.zzd |= 64;
        zzkgVar.zzk = z;
    }

    public static /* synthetic */ void M(zzkg zzkgVar, String str) {
        str.getClass();
        zzkgVar.zzd |= 1;
        zzkgVar.zze = str;
    }

    public static /* synthetic */ void N(zzkg zzkgVar, String str) {
        zzkgVar.zzd |= 2;
        zzkgVar.zzf = str;
    }

    public static zzke O() {
        return (zzke) zzb.t();
    }

    public static /* synthetic */ void Q(zzkg zzkgVar, int i) {
        zzkgVar.zzd |= 128;
        zzkgVar.zzl = i;
    }

    public static /* synthetic */ void R(zzkg zzkgVar, int i) {
        zzkgVar.zzd |= 256;
        zzkgVar.zzm = i;
    }

    public static /* synthetic */ void S(zzkg zzkgVar, int i) {
        zzkgVar.zzd |= 8;
        zzkgVar.zzh = i;
    }

    public static /* synthetic */ void T(zzkg zzkgVar, long j) {
        zzkgVar.zzd |= 16;
        zzkgVar.zzi = j;
    }

    public static /* synthetic */ void U(zzkg zzkgVar, long j) {
        zzkgVar.zzd |= 32;
        zzkgVar.zzj = j;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    public final Object n(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgp.C(zzb, "\u0004\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001\u1008\u0000\u0002\u1008\u0002\u0003\u1004\u0003\u0004\u1002\u0004\u0005\u1008\u0001\u0006\u1002\u0005\u0007\u1007\u0006\b\u1004\u0007\t\u1004\b\n\u1002\t\u000b\u1008\n\f\u1008\u000b\r\u1008\f\u000e\u1008\r\u000f\u1004\u000e", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new zzkg();
        }
        zzkf zzkfVar = null;
        if (i2 == 4) {
            return new zzke(zzkfVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
