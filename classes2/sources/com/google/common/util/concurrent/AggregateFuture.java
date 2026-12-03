package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes2.dex */
abstract class AggregateFuture<InputT, OutputT> extends AggregateFutureState<OutputT> {
    public static final Logger o = Logger.getLogger(AggregateFuture.class.getName());
    public ImmutableCollection l;
    public final boolean m;
    public final boolean n;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum ReleaseResourcesReason {
        OUTPUT_FUTURE_DONE,
        ALL_INPUT_FUTURES_PROCESSED
    }

    public AggregateFuture(ImmutableCollection immutableCollection, boolean z, boolean z2) {
        super(immutableCollection.size());
        this.l = (ImmutableCollection) Preconditions.r(immutableCollection);
        this.m = z;
        this.n = z2;
    }

    public static /* synthetic */ void N(AggregateFuture aggregateFuture, ListenableFuture listenableFuture, int i) {
        aggregateFuture.getClass();
        try {
            if (listenableFuture.isCancelled()) {
                aggregateFuture.l = null;
                aggregateFuture.cancel(false);
            } else {
                aggregateFuture.Q(i, listenableFuture);
            }
            aggregateFuture.R(null);
        } catch (Throwable th) {
            aggregateFuture.R(null);
            throw th;
        }
    }

    public static boolean O(Set set, Throwable th) {
        while (th != null) {
            if (!set.add(th)) {
                return false;
            }
            th = th.getCause();
        }
        return true;
    }

    public static void V(Throwable th) {
        o.log(Level.SEVERE, th instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
    }

    @Override // com.google.common.util.concurrent.AggregateFutureState
    public final void I(Set set) {
        Preconditions.r(set);
        if (isCancelled()) {
            return;
        }
        Throwable thA = a();
        Objects.requireNonNull(thA);
        O(set, thA);
    }

    public abstract void P(int i, Object obj);

    public final void Q(int i, Future future) {
        try {
            P(i, Futures.f(future));
        } catch (Error e) {
            e = e;
            T(e);
        } catch (RuntimeException e2) {
            e = e2;
            T(e);
        } catch (ExecutionException e3) {
            T(e3.getCause());
        }
    }

    public final void R(ImmutableCollection immutableCollection) {
        int iK = K();
        Preconditions.y(iK >= 0, "Less than 0 remaining futures");
        if (iK == 0) {
            X(immutableCollection);
        }
    }

    public abstract void S();

    public final void T(Throwable th) {
        Preconditions.r(th);
        if (this.m && !C(th) && O(L(), th)) {
            V(th);
        } else if (th instanceof Error) {
            V(th);
        }
    }

    public final void U() {
        Objects.requireNonNull(this.l);
        if (this.l.isEmpty()) {
            S();
            return;
        }
        if (!this.m) {
            final ImmutableCollection immutableCollection = this.n ? this.l : null;
            Runnable runnable = new Runnable() { // from class: com.google.common.util.concurrent.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.R(immutableCollection);
                }
            };
            UnmodifiableIterator unmodifiableIteratorI = this.l.i();
            while (unmodifiableIteratorI.hasNext()) {
                ((ListenableFuture) unmodifiableIteratorI.next()).W(runnable, MoreExecutors.a());
            }
            return;
        }
        UnmodifiableIterator unmodifiableIteratorI2 = this.l.i();
        final int i = 0;
        while (unmodifiableIteratorI2.hasNext()) {
            final ListenableFuture listenableFuture = (ListenableFuture) unmodifiableIteratorI2.next();
            listenableFuture.W(new Runnable() { // from class: com.google.common.util.concurrent.a
                @Override // java.lang.Runnable
                public final void run() {
                    AggregateFuture.N(this.a, listenableFuture, i);
                }
            }, MoreExecutors.a());
            i++;
        }
    }

    public final void X(ImmutableCollection immutableCollection) {
        if (immutableCollection != null) {
            UnmodifiableIterator unmodifiableIteratorI = immutableCollection.i();
            int i = 0;
            while (unmodifiableIteratorI.hasNext()) {
                Future future = (Future) unmodifiableIteratorI.next();
                if (!future.isCancelled()) {
                    Q(i, future);
                }
                i++;
            }
        }
        J();
        S();
        Y(ReleaseResourcesReason.ALL_INPUT_FUTURES_PROCESSED);
    }

    public void Y(ReleaseResourcesReason releaseResourcesReason) {
        Preconditions.r(releaseResourcesReason);
        this.l = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void m() {
        super.m();
        ImmutableCollection immutableCollection = this.l;
        Y(ReleaseResourcesReason.OUTPUT_FUTURE_DONE);
        if (isCancelled() && (immutableCollection != null)) {
            boolean zE = E();
            UnmodifiableIterator unmodifiableIteratorI = immutableCollection.i();
            while (unmodifiableIteratorI.hasNext()) {
                ((Future) unmodifiableIteratorI.next()).cancel(zE);
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String y() {
        ImmutableCollection immutableCollection = this.l;
        if (immutableCollection == null) {
            return super.y();
        }
        return "futures=" + immutableCollection;
    }
}
