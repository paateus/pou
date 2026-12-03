package com.google.crypto.tink.internal;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class TinkBugException extends RuntimeException {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface ThrowingRunnable {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface ThrowingSupplier<T> {
        Object get();
    }

    public TinkBugException(String str) {
        super(str);
    }

    public static Object a(ThrowingSupplier throwingSupplier) {
        try {
            return throwingSupplier.get();
        } catch (Exception e) {
            throw new TinkBugException(e);
        }
    }

    public TinkBugException(Throwable th) {
        super(th);
    }
}
