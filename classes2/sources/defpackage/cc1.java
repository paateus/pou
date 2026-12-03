package defpackage;

import java.util.Collections;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class cc1 extends bc1 {
    public static Map b(Map map) {
        map.getClass();
        return ((sb1) map).l();
    }

    public static Map c() {
        return new sb1();
    }

    public static Map d(int i) {
        return new sb1(i);
    }

    public static int e(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map f(lo1 lo1Var) {
        lo1Var.getClass();
        Map mapSingletonMap = Collections.singletonMap(lo1Var.c(), lo1Var.d());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static SortedMap g(lo1... lo1VarArr) {
        lo1VarArr.getClass();
        TreeMap treeMap = new TreeMap();
        dc1.s(treeMap, lo1VarArr);
        return treeMap;
    }

    public static final Map h(Map map) {
        map.getClass();
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }
}
