package com.google.android.gms.tasks;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzc implements Runnable {
    public final /* synthetic */ Task a;
    public final /* synthetic */ zzd b;

    public zzc(zzd zzdVar, Task task) {
        this.b = zzdVar;
        this.a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zN = this.a.n();
        zzd zzdVar = this.b;
        if (zN) {
            zzdVar.c.s();
            return;
        }
        try {
            this.b.c.r(zzdVar.b.a(this.a));
        } catch (RuntimeExecutionException e) {
            boolean z = e.getCause() instanceof Exception;
            zzd zzdVar2 = this.b;
            if (z) {
                zzdVar2.c.q((Exception) e.getCause());
            } else {
                zzdVar2.c.q(e);
            }
        } catch (Exception e2) {
            this.b.c.q(e2);
        }
    }
}
