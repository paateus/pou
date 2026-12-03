package com.google.common.escape;

import com.google.common.base.Preconditions;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class ArrayBasedEscaperMap {
    public static final char[][] b = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 0, 0);
    public final char[][] a;

    public ArrayBasedEscaperMap(char[][] cArr) {
        this.a = cArr;
    }

    public static ArrayBasedEscaperMap a(Map map) {
        return new ArrayBasedEscaperMap(b(map));
    }

    public static char[][] b(Map map) {
        Preconditions.r(map);
        if (map.isEmpty()) {
            return b;
        }
        char[][] cArr = new char[((Character) Collections.max(map.keySet())).charValue() + 1][];
        for (Character ch : map.keySet()) {
            cArr[ch.charValue()] = ((String) map.get(ch)).toCharArray();
        }
        return cArr;
    }

    public char[][] c() {
        return this.a;
    }
}
