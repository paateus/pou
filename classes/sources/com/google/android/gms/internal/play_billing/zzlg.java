package com.google.android.gms.internal.play_billing;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzlg extends zzgp implements zzhs {
    private static final zzlg zzb;
    private int zzd;
    private zzju zze;
    private long zzf;

    static {
        zzlg zzlgVar = new zzlg();
        zzb = zzlgVar;
        zzgp.g(zzlg.class, zzlgVar);
    }

    private zzlg() {
    }

    public static zzle E() {
        return (zzle) zzb.t();
    }

    public static /* synthetic */ void G(zzlg zzlgVar, zzju zzjuVar) {
        zzjuVar.getClass();
        zzlgVar.zze = zzjuVar;
        zzlgVar.zzd |= 1;
    }

    public static /* synthetic */ void H(zzlg zzlgVar, long j) {
        zzlgVar.zzd |= 2;
        zzlgVar.zzf = j;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    public final Object n(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgp.C(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1002\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzlg();
        }
        zzlf zzlfVar = null;
        if (i2 == 4) {
            return new zzle(zzlfVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
