package com.google.android.gms.tasks;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzg implements Runnable {
    public final /* synthetic */ zzh a;

    public zzg(zzh zzhVar) {
        this.a = zzhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.b) {
            try {
                zzh zzhVar = this.a;
                if (zzhVar.c != null) {
                    zzhVar.c.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
