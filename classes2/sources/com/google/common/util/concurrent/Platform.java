package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes2.dex */
final class Platform {
    private Platform() {
    }

    public static boolean a(Throwable th, Class cls) {
        return cls.isInstance(th);
    }

    public static void b(Throwable th) {
        Preconditions.r(th);
        if (th instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }
}
