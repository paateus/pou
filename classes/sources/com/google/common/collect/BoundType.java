package com.google.common.collect;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public enum BoundType {
    OPEN(false),
    CLOSED(true);

    public final boolean a;

    BoundType(boolean z) {
        this.a = z;
    }

    public static BoundType e(boolean z) {
        return z ? CLOSED : OPEN;
    }
}
