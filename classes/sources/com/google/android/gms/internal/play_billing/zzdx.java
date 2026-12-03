package com.google.android.gms.internal.play_billing;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzdx extends zzgp implements zzhs {
    private static final zzdx zzb;
    private int zzd = 0;
    private Object zze;

    static {
        zzdx zzdxVar = new zzdx();
        zzb = zzdxVar;
        zzgp.g(zzdx.class, zzdxVar);
    }

    private zzdx() {
    }

    public static zzdx F(byte[] bArr) {
        return (zzdx) zzgp.y(zzb, bArr);
    }

    public final zzeg G() {
        return this.zzd == 2 ? (zzeg) this.zze : zzeg.F();
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    public final Object n(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgp.C(zzb, "\u0004\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001;\u0000\u0002<\u0000", new Object[]{"zze", "zzd", zzeg.class});
        }
        if (i2 == 3) {
            return new zzdx();
        }
        zzdw zzdwVar = null;
        if (i2 == 4) {
            return new zzdv(zzdwVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
