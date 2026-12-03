package com.google.android.gms.tasks;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzm implements Runnable {
    public final /* synthetic */ Task a;
    public final /* synthetic */ zzn b;

    public zzm(zzn zznVar, Task task) {
        this.b = zznVar;
        this.a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.b) {
            try {
                zzn zznVar = this.b;
                if (zznVar.c != null) {
                    zznVar.c.onSuccess(this.a.m());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
