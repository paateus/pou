package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l21 implements ListenableFuture {
    public final b21 a;
    public final xj2 b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements nm0 {
        public a() {
            super(1);
        }

        public final void a(Throwable th) {
            if (th == null) {
                if (l21.this.b.isDone()) {
                    return;
                }
                kn.a("Failed requirement.");
                return;
            }
            boolean z = th instanceof CancellationException;
            l21 l21Var = l21.this;
            if (z) {
                l21Var.b.cancel(true);
                return;
            }
            xj2 xj2Var = l21Var.b;
            Throwable cause = th.getCause();
            if (cause != null) {
                th = cause;
            }
            xj2Var.p(th);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return j03.a;
        }
    }

    public l21(b21 b21Var, xj2 xj2Var) {
        b21Var.getClass();
        xj2Var.getClass();
        this.a = b21Var;
        this.b = xj2Var;
        b21Var.a0(new a());
    }

    public void W(Runnable runnable, Executor executor) {
        this.b.W(runnable, executor);
    }

    public final void b(Object obj) {
        this.b.o(obj);
    }

    public boolean cancel(boolean z) {
        return this.b.cancel(z);
    }

    public Object get() {
        return this.b.get();
    }

    public boolean isCancelled() {
        return this.b.isCancelled();
    }

    public boolean isDone() {
        return this.b.isDone();
    }

    public Object get(long j, TimeUnit timeUnit) {
        return this.b.get(j, timeUnit);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ l21(b21 b21Var, xj2 xj2Var, int i, d50 d50Var) {
        if ((i & 2) != 0) {
            xj2Var = xj2.s();
            xj2Var.getClass();
        }
        this(b21Var, xj2Var);
    }
}
