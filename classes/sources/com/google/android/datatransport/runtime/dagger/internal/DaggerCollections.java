package com.google.android.datatransport.runtime.dagger.internal;

import java.util.HashSet;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class DaggerCollections {
    private DaggerCollections() {
    }

    public static int a(int i) {
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static HashSet b(int i) {
        return new HashSet(a(i));
    }

    public static LinkedHashMap c(int i) {
        return new LinkedHashMap(a(i));
    }
}
