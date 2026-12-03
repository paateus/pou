package ads_mobile_sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class kq0 {
    public final o20 a;
    public final Map b;
    public final ub3 c;

    public kq0(o20 o20Var, Map map, ub3 ub3Var) {
        o20Var.getClass();
        map.getClass();
        ub3Var.getClass();
        this.a = o20Var;
        this.b = map;
        this.c = ub3Var;
    }

    public static defpackage.lo1 a(Map map, jq0 jq0Var) {
        map.getClass();
        jq0Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (((Boolean) jq0Var.invoke(entry)).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            } else {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return new defpackage.lo1(linkedHashMap, linkedHashMap2);
    }

    public final Map f() {
        return this.b;
    }

    public final o20 g() {
        return this.a;
    }

    public final ub3 i() {
        return this.c;
    }
}
