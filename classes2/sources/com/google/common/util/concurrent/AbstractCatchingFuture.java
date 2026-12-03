package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.FluentFuture;
import com.google.common.util.concurrent.internal.InternalFutureFailureAccess;
import com.google.common.util.concurrent.internal.InternalFutures;
import java.lang.Throwable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes2.dex */
abstract class AbstractCatchingFuture<V, X extends Throwable, F, T> extends FluentFuture.TrustedFuture<V> implements Runnable {
    public ListenableFuture h;
    public Class i;
    public Object j;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class AsyncCatchingFuture<V, X extends Throwable> extends AbstractCatchingFuture<V, X, AsyncFunction<? super X, ? extends V>, ListenableFuture<? extends V>> {
        public AsyncCatchingFuture(ListenableFuture listenableFuture, Class cls, AsyncFunction asyncFunction) {
            super(listenableFuture, cls, asyncFunction);
        }

        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        /* renamed from: O, reason: merged with bridge method [inline-methods] */
        public ListenableFuture M(AsyncFunction asyncFunction, Throwable th) {
            ListenableFuture listenableFutureApply = asyncFunction.apply(th);
            Preconditions.t(listenableFutureApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", asyncFunction);
            return listenableFutureApply;
        }

        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        /* renamed from: P, reason: merged with bridge method [inline-methods] */
        public void N(ListenableFuture listenableFuture) {
            D(listenableFuture);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class CatchingFuture<V, X extends Throwable> extends AbstractCatchingFuture<V, X, Function<? super X, ? extends V>, V> {
        public CatchingFuture(ListenableFuture listenableFuture, Class cls, Function function) {
            super(listenableFuture, cls, function);
        }

        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        public void N(Object obj) {
            B(obj);
        }

        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        /* renamed from: O, reason: merged with bridge method [inline-methods] */
        public Object M(Function function, Throwable th) {
            return function.apply(th);
        }
    }

    public AbstractCatchingFuture(ListenableFuture listenableFuture, Class cls, Object obj) {
        this.h = (ListenableFuture) Preconditions.r(listenableFuture);
        this.i = (Class) Preconditions.r(cls);
        this.j = Preconditions.r(obj);
    }

    public static ListenableFuture K(ListenableFuture listenableFuture, Class cls, Function function, Executor executor) {
        CatchingFuture catchingFuture = new CatchingFuture(listenableFuture, cls, function);
        listenableFuture.W(catchingFuture, MoreExecutors.g(executor, catchingFuture));
        return catchingFuture;
    }

    public static ListenableFuture L(ListenableFuture listenableFuture, Class cls, AsyncFunction asyncFunction, Executor executor) {
        AsyncCatchingFuture asyncCatchingFuture = new AsyncCatchingFuture(listenableFuture, cls, asyncFunction);
        listenableFuture.W(asyncCatchingFuture, MoreExecutors.g(executor, asyncCatchingFuture));
        return asyncCatchingFuture;
    }

    public abstract Object M(Object obj, Throwable th);

    public abstract void N(Object obj);

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void m() {
        x(this.h);
        this.h = null;
        this.i = null;
        this.j = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable e;
        ListenableFuture listenableFuture = this.h;
        Class cls = this.i;
        Object obj = this.j;
        if (((obj == null) || ((listenableFuture == 0) | (cls == null))) || isCancelled()) {
            return;
        }
        this.h = null;
        try {
            e = listenableFuture instanceof InternalFutureFailureAccess ? InternalFutures.a((InternalFutureFailureAccess) listenableFuture) : null;
        } catch (Error e2) {
            e = e2;
        } catch (RuntimeException e3) {
            e = e3;
        } catch (ExecutionException e4) {
            Throwable cause = e4.getCause();
            if (cause == null) {
                cause = new NullPointerException("Future type " + listenableFuture.getClass() + " threw " + e4.getClass() + " without a cause");
            }
            e = cause;
        }
        Object objF = e == null ? Futures.f(listenableFuture) : null;
        if (e == null) {
            B(NullnessCasts.a(objF));
            return;
        }
        if (!Platform.a(e, cls)) {
            D(listenableFuture);
            return;
        }
        try {
            Object objM = M(obj, e);
            this.i = null;
            this.j = null;
            N(objM);
        } catch (Throwable th) {
            try {
                Platform.b(th);
                C(th);
            } finally {
                this.i = null;
                this.j = null;
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public String y() {
        String str;
        ListenableFuture listenableFuture = this.h;
        Class cls = this.i;
        Object obj = this.j;
        String strY = super.y();
        if (listenableFuture != null) {
            str = "inputFuture=[" + listenableFuture + "], ";
        } else {
            str = "";
        }
        if (cls == null || obj == null) {
            if (strY != null) {
                return str.concat(strY);
            }
            return null;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + obj + "]";
    }
}
