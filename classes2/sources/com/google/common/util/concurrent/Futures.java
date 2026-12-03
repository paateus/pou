package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.CollectionFuture;
import com.google.common.util.concurrent.ImmediateFuture;
import com.google.common.util.concurrent.internal.InternalFutureFailureAccess;
import com.google.common.util.concurrent.internal.InternalFutures;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes2.dex */
public final class Futures extends GwtFuturesCatchingSpecialization {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class CallbackListener<V> implements Runnable {
        public final Future a;
        public final FutureCallback b;

        public CallbackListener(Future future, FutureCallback futureCallback) {
            this.a = future;
            this.b = futureCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thA;
            Object obj = this.a;
            if ((obj instanceof InternalFutureFailureAccess) && (thA = InternalFutures.a((InternalFutureFailureAccess) obj)) != null) {
                this.b.onFailure(thA);
                return;
            }
            try {
                this.b.onSuccess(Futures.f(this.a));
            } catch (Error e) {
                e = e;
                this.b.onFailure(e);
            } catch (RuntimeException e2) {
                e = e2;
                this.b.onFailure(e);
            } catch (ExecutionException e3) {
                this.b.onFailure(e3.getCause());
            }
        }

        public String toString() {
            return MoreObjects.c(this).j(this.b).toString();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class InCompletionOrderFuture<T> extends AbstractFuture<T> {
        public InCompletionOrderState h;

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public boolean cancel(boolean z) {
            InCompletionOrderState inCompletionOrderState = this.h;
            if (!super.cancel(z)) {
                return false;
            }
            Objects.requireNonNull(inCompletionOrderState);
            inCompletionOrderState.e(z);
            return true;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        public void m() {
            this.h = null;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        public String y() {
            InCompletionOrderState inCompletionOrderState = this.h;
            if (inCompletionOrderState == null) {
                return null;
            }
            return "inputCount=[" + inCompletionOrderState.d.length + "], remaining=[" + inCompletionOrderState.c.get() + "]";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class InCompletionOrderState<T> {
        public boolean a;
        public boolean b;
        public final AtomicInteger c;
        public final ListenableFuture[] d;

        public final void d() {
            if (this.c.decrementAndGet() == 0 && this.a) {
                for (ListenableFuture listenableFuture : this.d) {
                    if (listenableFuture != null) {
                        listenableFuture.cancel(this.b);
                    }
                }
            }
        }

        public final void e(boolean z) {
            this.a = true;
            if (!z) {
                this.b = false;
            }
            d();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class NonCancellationPropagatingFuture<V> extends AbstractFuture.TrustedFuture<V> implements Runnable {
        public ListenableFuture h;

        public NonCancellationPropagatingFuture(ListenableFuture listenableFuture) {
            this.h = listenableFuture;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        public void m() {
            this.h = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            ListenableFuture listenableFuture = this.h;
            if (listenableFuture != null) {
                D(listenableFuture);
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        public String y() {
            ListenableFuture listenableFuture = this.h;
            if (listenableFuture == null) {
                return null;
            }
            return "delegate=[" + listenableFuture + "]";
        }
    }

    private Futures() {
    }

    public static void a(ListenableFuture listenableFuture, FutureCallback futureCallback, Executor executor) {
        Preconditions.r(futureCallback);
        listenableFuture.W(new CallbackListener(listenableFuture, futureCallback), executor);
    }

    public static ListenableFuture b(Iterable iterable) {
        return new CollectionFuture.ListFuture(ImmutableList.s(iterable), true);
    }

    public static ListenableFuture c(ListenableFuture... listenableFutureArr) {
        return new CollectionFuture.ListFuture(ImmutableList.x(listenableFutureArr), true);
    }

    public static ListenableFuture d(ListenableFuture listenableFuture, Class cls, Function function, Executor executor) {
        return AbstractCatchingFuture.K(listenableFuture, cls, function, executor);
    }

    public static ListenableFuture e(ListenableFuture listenableFuture, Class cls, AsyncFunction asyncFunction, Executor executor) {
        return AbstractCatchingFuture.L(listenableFuture, cls, asyncFunction, executor);
    }

    public static Object f(Future future) {
        Preconditions.C(future.isDone(), "Future was expected to be done: %s", future);
        return Uninterruptibles.a(future);
    }

    public static ListenableFuture g() {
        ImmediateFuture.ImmediateCancelledFuture immediateCancelledFuture = ImmediateFuture.ImmediateCancelledFuture.h;
        return immediateCancelledFuture != null ? immediateCancelledFuture : new ImmediateFuture.ImmediateCancelledFuture();
    }

    public static ListenableFuture h(Throwable th) {
        Preconditions.r(th);
        return new ImmediateFuture.ImmediateFailedFuture(th);
    }

    public static ListenableFuture i(Object obj) {
        return obj == null ? ImmediateFuture.b : new ImmediateFuture(obj);
    }

    public static ListenableFuture j() {
        return ImmediateFuture.b;
    }

    public static ListenableFuture k(ListenableFuture listenableFuture) {
        if (listenableFuture.isDone()) {
            return listenableFuture;
        }
        NonCancellationPropagatingFuture nonCancellationPropagatingFuture = new NonCancellationPropagatingFuture(listenableFuture);
        listenableFuture.W(nonCancellationPropagatingFuture, MoreExecutors.a());
        return nonCancellationPropagatingFuture;
    }

    public static ListenableFuture l(Runnable runnable, Executor executor) {
        TrustedListenableFutureTask trustedListenableFutureTaskK = TrustedListenableFutureTask.K(runnable, null);
        executor.execute(trustedListenableFutureTaskK);
        return trustedListenableFutureTaskK;
    }

    public static ListenableFuture m(Callable callable, Executor executor) {
        TrustedListenableFutureTask trustedListenableFutureTaskL = TrustedListenableFutureTask.L(callable);
        executor.execute(trustedListenableFutureTaskL);
        return trustedListenableFutureTaskL;
    }

    public static ListenableFuture n(ListenableFuture listenableFuture, Function function, Executor executor) {
        return AbstractTransformFuture.K(listenableFuture, function, executor);
    }

    public static ListenableFuture o(ListenableFuture listenableFuture, AsyncFunction asyncFunction, Executor executor) {
        return AbstractTransformFuture.L(listenableFuture, asyncFunction, executor);
    }

    public static FutureCombiner p(Iterable iterable) {
        return new FutureCombiner(false, ImmutableList.s(iterable), null);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class FutureCombiner<V> {
        public final boolean a;
        public final ImmutableList b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: com.google.common.util.concurrent.Futures$FutureCombiner$1, reason: invalid class name */
        class AnonymousClass1 implements Callable<Void> {
            public final /* synthetic */ Runnable a;

            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.a.run();
                return null;
            }
        }

        public FutureCombiner(boolean z, ImmutableList immutableList) {
            this.a = z;
            this.b = immutableList;
        }

        public ListenableFuture a(Callable callable, Executor executor) {
            return new CombinedFuture(this.b, this.a, executor, callable);
        }

        public /* synthetic */ FutureCombiner(boolean z, ImmutableList immutableList, AnonymousClass1 anonymousClass1) {
            this(z, immutableList);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.util.concurrent.Futures$1, reason: invalid class name */
    class AnonymousClass1 implements Future<Object> {
        public final /* synthetic */ Future a;
        public final /* synthetic */ Function b;

        public final Object a(Object obj) throws ExecutionException {
            try {
                return this.b.apply(obj);
            } catch (Error | RuntimeException e) {
                throw new ExecutionException(e);
            }
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z) {
            return this.a.cancel(z);
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return a(this.a.get());
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.a.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.a.isDone();
        }

        @Override // java.util.concurrent.Future
        public Object get(long j, TimeUnit timeUnit) {
            return a(this.a.get(j, timeUnit));
        }
    }
}
