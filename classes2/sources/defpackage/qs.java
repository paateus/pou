package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class qs {
    public static final void a(z02 z02Var, Throwable th) {
        if (th != null) {
            cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionA == null) {
                cancellationExceptionA = vc0.a("Channel was consumed, consumer had failed", th);
            }
        }
        z02Var.c(cancellationExceptionA);
    }
}
