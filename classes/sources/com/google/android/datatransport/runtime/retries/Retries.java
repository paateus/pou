package com.google.android.datatransport.runtime.retries;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class Retries {
    private Retries() {
    }

    public static Object a(int i, Object obj, Function function, RetryStrategy retryStrategy) {
        Object objApply;
        if (i < 1) {
            return function.apply(obj);
        }
        do {
            objApply = function.apply(obj);
            obj = retryStrategy.a(obj, objApply);
            if (obj == null) {
                break;
            }
            i--;
        } while (i >= 1);
        return objApply;
    }
}
