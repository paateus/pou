package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzkh extends zzqm implements zzrr {
    private static final zzkh zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;
    private boolean zzn;
    private boolean zzo;

    static {
        zzkh zzkhVar = new zzkh();
        zzb = zzkhVar;
        zzqm.y(zzkh.class, zzkhVar);
    }

    private zzkh() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    public final Object i(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzqm.v(zzb, "\u0004\u000b\u0000\u0001\u0001\u0010\u000b\u0000\u0000\u0000\u0001\u1007\u0000\u0002\u1007\u0001\u0003\u1007\u0002\u0004\u1007\u0003\u0005\u1007\u0006\u0006\u1007\u0004\u0007\u1007\u0005\b\u1007\u0007\u000e\u1007\b\u000f\u1007\t\u0010\u1007\n", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzk", "zzi", "zzj", "zzl", "zzm", "zzn", "zzo"});
        }
        if (i2 == 3) {
            return new zzkh();
        }
        zzkz zzkzVar = null;
        if (i2 == 4) {
            return new zzkg(zzkzVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
