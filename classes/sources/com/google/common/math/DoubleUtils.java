package com.google.common.math;

import com.google.common.base.Preconditions;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class DoubleUtils {
    private DoubleUtils() {
    }

    public static double a(double d) {
        Preconditions.d(!Double.isNaN(d));
        return Math.max(d, 0.0d);
    }
}
