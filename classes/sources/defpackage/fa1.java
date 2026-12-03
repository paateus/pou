package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fa1 implements Runnable {
    public final /* synthetic */ xp a;
    public final /* synthetic */ ListenableFuture b;

    public fa1(xp xpVar, ListenableFuture listenableFuture) {
        this.a = xpVar;
        this.b = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.resumeWith(l32.b(this.b.get()));
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                cause = th;
            }
            boolean z = th instanceof CancellationException;
            xp xpVar = this.a;
            if (z) {
                xpVar.v(cause);
            } else {
                a aVar = l32.b;
                xpVar.resumeWith(l32.b(n32.a(cause)));
            }
        }
    }
}
