package com.google.common.util.concurrent;

import com.google.errorprone.annotations.DoNotMock;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@DoNotMock
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes2.dex */
public interface ListenableFuture<V> extends Future<V> {
    void W(Runnable runnable, Executor executor);
}
