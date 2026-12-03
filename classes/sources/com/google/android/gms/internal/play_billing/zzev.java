package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzev extends zzgp implements zzhs {
    private static final zzev zzb;
    private int zzd;
    private String zze = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        zzev zzevVar = new zzev();
        zzb = zzevVar;
        zzgp.g(zzev.class, zzevVar);
    }

    private zzev() {
    }

    public static zzeu E() {
        return (zzeu) zzb.t();
    }

    public static /* synthetic */ void G(zzev zzevVar, String str) {
        zzevVar.zzd |= 1;
        zzevVar.zze = str;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    public final Object n(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgp.C(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u1008\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzev();
        }
        zzew zzewVar = null;
        if (i2 == 4) {
            return new zzeu(zzewVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
