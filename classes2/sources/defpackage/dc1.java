package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class dc1 extends cc1 {
    public static Map i() {
        vb0 vb0Var = vb0.a;
        vb0Var.getClass();
        return vb0Var;
    }

    public static Object j(Map map, Object obj) {
        map.getClass();
        return bc1.a(map, obj);
    }

    public static HashMap k(lo1... lo1VarArr) {
        lo1VarArr.getClass();
        HashMap map = new HashMap(cc1.e(lo1VarArr.length));
        s(map, lo1VarArr);
        return map;
    }

    public static Map l(lo1... lo1VarArr) {
        lo1VarArr.getClass();
        return lo1VarArr.length > 0 ? w(lo1VarArr, new LinkedHashMap(cc1.e(lo1VarArr.length))) : i();
    }

    public static Map m(Map map, Object obj) {
        map.getClass();
        Map mapX = x(map);
        mapX.remove(obj);
        return o(mapX);
    }

    public static Map n(lo1... lo1VarArr) {
        lo1VarArr.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(cc1.e(lo1VarArr.length));
        s(linkedHashMap, lo1VarArr);
        return linkedHashMap;
    }

    public static final Map o(Map map) {
        map.getClass();
        int size = map.size();
        return size != 0 ? size != 1 ? map : cc1.h(map) : i();
    }

    public static Map p(Map map, lo1 lo1Var) {
        map.getClass();
        lo1Var.getClass();
        if (map.isEmpty()) {
            return cc1.f(lo1Var);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(lo1Var.c(), lo1Var.d());
        return linkedHashMap;
    }

    public static Map q(Map map, Map map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static final void r(Map map, Iterable iterable) {
        map.getClass();
        iterable.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            lo1 lo1Var = (lo1) it.next();
            map.put(lo1Var.a(), lo1Var.b());
        }
    }

    public static final void s(Map map, lo1[] lo1VarArr) {
        map.getClass();
        lo1VarArr.getClass();
        for (lo1 lo1Var : lo1VarArr) {
            map.put(lo1Var.a(), lo1Var.b());
        }
    }

    public static Map t(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return o(u(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return i();
        }
        if (size != 1) {
            return u(iterable, new LinkedHashMap(cc1.e(collection.size())));
        }
        return cc1.f((lo1) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
    }

    public static final Map u(Iterable iterable, Map map) {
        iterable.getClass();
        map.getClass();
        r(map, iterable);
        return map;
    }

    public static Map v(Map map) {
        map.getClass();
        int size = map.size();
        return size != 0 ? size != 1 ? x(map) : cc1.h(map) : i();
    }

    public static final Map w(lo1[] lo1VarArr, Map map) {
        lo1VarArr.getClass();
        map.getClass();
        s(map, lo1VarArr);
        return map;
    }

    public static Map x(Map map) {
        map.getClass();
        return new LinkedHashMap(map);
    }
}
