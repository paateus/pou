package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzde implements Runnable {
    public final zzdk a;
    public final zzdd b;

    public zzde(zzdk zzdkVar, zzdd zzddVar) {
        this.a = zzdkVar;
        this.b = zzddVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Throwable thA;
        zzdk zzdkVar = this.a;
        if ((zzdkVar instanceof zzdq) && (thA = zzdr.a((zzdq) zzdkVar)) != null) {
            this.b.b(thA);
            return;
        }
        try {
            if (!zzdkVar.isDone()) {
                throw new IllegalStateException(zzbo.b("Future was expected to be done: %s", zzdkVar));
            }
            boolean z = false;
            Future future = zzdkVar;
            while (true) {
                try {
                    obj = future.get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                    future = future;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            this.b.a(obj);
        } catch (ExecutionException e) {
            this.b.b(e.getCause());
        } catch (Throwable th2) {
            this.b.b(th2);
        }
    }

    public final String toString() {
        zzbh zzbhVarA = zzbj.a(this);
        zzbhVarA.a(this.b);
        return zzbhVarA.toString();
    }
}
