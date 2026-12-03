package com.google.android.gms.internal.playcore_hsdp;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzi implements zzg {
    public final zzk a = new zzk();
    public volatile zzg b;
    public Object c;

    public zzi(zzg zzgVar) {
        this.b = zzgVar;
    }

    public final String toString() {
        Object obj = this.b;
        if (obj == null) {
            obj = "<supplier that returned " + String.valueOf(this.c) + ">";
        }
        return "Suppliers.memoize(" + obj.toString() + ")";
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzg
    public final Object zza() {
        if (this.b != null) {
            synchronized (this.a) {
                try {
                    if (this.b != null) {
                        Object objZza = this.b.zza();
                        this.c = objZza;
                        this.b = null;
                        return objZza;
                    }
                } finally {
                }
            }
        }
        return this.c;
    }
}
