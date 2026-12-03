package com.google.common.collect;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class Platform {
    private Platform() {
    }

    public static Object[] a(Object[] objArr, int i, int i2, Object[] objArr2) {
        return Arrays.copyOfRange(objArr, i, i2, objArr2.getClass());
    }

    public static Object[] b(Object[] objArr, int i) {
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, 0);
        }
        return Arrays.copyOf(objArr, i);
    }

    public static Map c(int i) {
        return CompactHashMap.y(i);
    }

    public static Set d(int i) {
        return CompactHashSet.h(i);
    }

    public static Map e(int i) {
        return CompactLinkedHashMap.d0(i);
    }

    public static Set f(int i) {
        return CompactLinkedHashSet.L(i);
    }

    public static Set g() {
        return CompactHashSet.f();
    }

    public static Map h() {
        return CompactHashMap.s();
    }

    public static MapMaker i(MapMaker mapMaker) {
        return mapMaker.l();
    }
}
