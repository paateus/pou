package com.google.android.gms.tasks;

import com.google.android.gms.common.internal.Preconditions;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzk implements Runnable {
    public final /* synthetic */ Task a;
    public final /* synthetic */ zzl b;

    public zzk(zzl zzlVar, Task task) {
        this.b = zzlVar;
        this.a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.b) {
            try {
                zzl zzlVar = this.b;
                if (zzlVar.c != null) {
                    zzlVar.c.onFailure((Exception) Preconditions.i(this.a.l()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
