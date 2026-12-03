package com.google.android.gms.internal.consent_sdk;

import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzhc extends zzqm implements zzrr {
    private static final zzhc zzb;
    private int zzd;
    private zzgy zze;
    private zzha zzg;
    private zzgw zzh;
    private zzgt zzi;
    private String zzf = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private zzqr zzj = zzqm.t();

    static {
        zzhc zzhcVar = new zzhc();
        zzb = zzhcVar;
        zzqm.y(zzhc.class, zzhcVar);
    }

    private zzhc() {
    }

    public static /* synthetic */ void B(zzhc zzhcVar, String str) {
        str.getClass();
        zzqr zzqrVar = zzhcVar.zzj;
        if (!zzqrVar.m()) {
            int size = zzqrVar.size();
            zzhcVar.zzj = zzqrVar.j(size + size);
        }
        zzhcVar.zzj.add(str);
    }

    public static /* synthetic */ void C(zzhc zzhcVar, String str) {
        zzhcVar.zzd |= 2;
        zzhcVar.zzf = str;
    }

    public static /* synthetic */ void D(zzhc zzhcVar, zzgt zzgtVar) {
        zzhcVar.zzi = zzgtVar;
        zzhcVar.zzd |= 16;
    }

    public static /* synthetic */ void E(zzhc zzhcVar, zzgw zzgwVar) {
        zzgwVar.getClass();
        zzhcVar.zzh = zzgwVar;
        zzhcVar.zzd |= 8;
    }

    public static /* synthetic */ void F(zzhc zzhcVar, zzgy zzgyVar) {
        zzgyVar.getClass();
        zzhcVar.zze = zzgyVar;
        zzhcVar.zzd |= 1;
    }

    public static /* synthetic */ void G(zzhc zzhcVar, zzha zzhaVar) {
        zzhaVar.getClass();
        zzhcVar.zzg = zzhaVar;
        zzhcVar.zzd |= 4;
    }

    public static zzgu z() {
        return (zzgu) zzb.l();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    public final Object i(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzqm.v(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u1009\u0000\u0002\u1208\u0001\u0003\u1009\u0002\u0004\u1009\u0003\u0005\u1009\u0004\u0006\u021a", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new zzhc();
        }
        zzhb zzhbVar = null;
        if (i2 == 4) {
            return new zzgu(zzhbVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
