package com.google.common.cache;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import java.io.Serializable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class CacheLoader<K, V> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.cache.CacheLoader$1, reason: invalid class name */
    class AnonymousClass1 extends CacheLoader<Object, Object> {
        public final /* synthetic */ CacheLoader a;
        public final /* synthetic */ Executor b;

        @Override // com.google.common.cache.CacheLoader
        public Object a(Object obj) {
            return this.a.a(obj);
        }

        @Override // com.google.common.cache.CacheLoader
        public ListenableFuture b(final Object obj, final Object obj2) {
            final CacheLoader cacheLoader = this.a;
            ListenableFutureTask listenableFutureTaskA = ListenableFutureTask.a(new Callable() { // from class: com.google.common.cache.a
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return cacheLoader.b(obj, obj2).get();
                }
            });
            this.b.execute(listenableFutureTaskA);
            return listenableFutureTaskA;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class FunctionToCacheLoader<K, V> extends CacheLoader<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        public final Function a;

        @Override // com.google.common.cache.CacheLoader
        public Object a(Object obj) {
            return this.a.apply(Preconditions.r(obj));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class InvalidCacheLoadException extends RuntimeException {
        public InvalidCacheLoadException(String str) {
            super(str);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SupplierToCacheLoader<V> extends CacheLoader<Object, V> implements Serializable {
        private static final long serialVersionUID = 0;
        public final Supplier a;

        @Override // com.google.common.cache.CacheLoader
        public Object a(Object obj) {
            Preconditions.r(obj);
            return this.a.get();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class UnsupportedLoadingOperationException extends UnsupportedOperationException {
    }

    public abstract Object a(Object obj);

    public ListenableFuture b(Object obj, Object obj2) {
        Preconditions.r(obj);
        Preconditions.r(obj2);
        return Futures.i(a(obj));
    }
}
