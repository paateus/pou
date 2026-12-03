package com.google.common.util.concurrent;

import com.google.common.util.concurrent.JdkFutureAdapters;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes2.dex */
public final class JdkFutureAdapters {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class ListenableFutureAdapter<V> extends ForwardingFuture<V> implements ListenableFuture<V> {
        public static final ThreadFactory e;
        public static final Executor f;
        public final Executor a;
        public final ExecutionList b;
        public final AtomicBoolean c;
        public final Future d;

        static {
            ThreadFactory threadFactoryB = new ThreadFactoryBuilder().e(true).f("ListenableFutureAdapter-thread-%d").b();
            e = threadFactoryB;
            f = Executors.newCachedThreadPool(threadFactoryB);
        }

        public static /* synthetic */ void Q0(ListenableFutureAdapter listenableFutureAdapter) {
            listenableFutureAdapter.getClass();
            try {
                Uninterruptibles.a(listenableFutureAdapter.d);
            } catch (Error | RuntimeException | ExecutionException unused) {
            }
            listenableFutureAdapter.b.b();
        }

        @Override // com.google.common.util.concurrent.ForwardingFuture
        /* renamed from: P0 */
        public Future O0() {
            return this.d;
        }

        @Override // com.google.common.util.concurrent.ListenableFuture
        public void W(Runnable runnable, Executor executor) {
            this.b.a(runnable, executor);
            if (this.c.compareAndSet(false, true)) {
                if (this.d.isDone()) {
                    this.b.b();
                } else {
                    this.a.execute(new Runnable() { // from class: com.google.common.util.concurrent.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            JdkFutureAdapters.ListenableFutureAdapter.Q0(this.a);
                        }
                    });
                }
            }
        }
    }

    private JdkFutureAdapters() {
    }
}
