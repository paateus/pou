package com.google.common.util.concurrent;

import com.google.common.collect.ForwardingObject;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes2.dex */
public abstract class ForwardingFuture<V> extends ForwardingObject implements Future<V> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class SimpleForwardingFuture<V> extends ForwardingFuture<V> {
        public final Future a;

        @Override // com.google.common.util.concurrent.ForwardingFuture
        /* renamed from: P0, reason: merged with bridge method [inline-methods] */
        public final Future O0() {
            return this.a;
        }
    }

    @Override // 
    /* renamed from: P0 */
    public abstract Future O0();

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return O0().cancel(z);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return O0().get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return O0().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return O0().isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return O0().get(j, timeUnit);
    }
}
