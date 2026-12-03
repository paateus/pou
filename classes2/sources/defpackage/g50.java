package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class g50 extends dd0 implements Executor {
    public static final g50 d = new g50();
    public static final h20 e = h20.p(b13.c, eu2.e("kotlinx.coroutines.io.parallelism", h02.c(64, cu2.a()), 0, 0, 12, null), null, 2, null);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        j(sb0.a, runnable);
    }

    @Override // defpackage.h20
    public void j(a20 a20Var, Runnable runnable) {
        e.j(a20Var, runnable);
    }

    @Override // defpackage.h20
    public void m(a20 a20Var, Runnable runnable) {
        e.m(a20Var, runnable);
    }

    @Override // defpackage.h20
    public h20 o(int i, String str) {
        return b13.c.o(i, str);
    }

    @Override // defpackage.h20
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // defpackage.dd0
    public Executor u() {
        return this;
    }
}
