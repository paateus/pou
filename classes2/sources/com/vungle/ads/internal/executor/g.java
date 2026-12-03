package com.vungle.ads.internal.executor;

import com.vungle.ads.internal.executor.g;
import defpackage.lm0;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class g {
    public static final h a(Runnable runnable, Runnable runnable2) {
        int i = j.b;
        return runnable instanceof com.vungle.ads.internal.task.i ? new e(runnable, runnable2) : new f(runnable, runnable2);
    }

    public static Callable b(final Callable callable, final i iVar) {
        return new Callable() { // from class: ro3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return g.a(callable, iVar);
            }
        };
    }

    public static final Object a(Callable callable, lm0 lm0Var) {
        callable.getClass();
        lm0Var.getClass();
        try {
            return callable.call();
        } catch (OutOfMemoryError unused) {
            lm0Var.invoke();
            return null;
        }
    }
}
