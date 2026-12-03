package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes2.dex */
public abstract class ForwardingListenableFuture<V> extends ForwardingFuture<V> implements ListenableFuture<V> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class SimpleForwardingListenableFuture<V> extends ForwardingListenableFuture<V> {
        public final ListenableFuture a;

        public SimpleForwardingListenableFuture(ListenableFuture listenableFuture) {
            this.a = (ListenableFuture) Preconditions.r(listenableFuture);
        }

        @Override // com.google.common.util.concurrent.ForwardingListenableFuture, com.google.common.util.concurrent.ForwardingFuture
        /* renamed from: Q0, reason: merged with bridge method [inline-methods] */
        public final ListenableFuture O0() {
            return this.a;
        }
    }

    @Override // com.google.common.util.concurrent.ForwardingFuture
    /* renamed from: Q0 */
    public abstract ListenableFuture O0();

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void W(Runnable runnable, Executor executor) {
        O0().W(runnable, executor);
    }
}
