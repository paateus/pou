package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nq0 extends LinkedHashMap {
    public final int a;
    public final Object b;
    public final List c;

    public nq0(int i, ArrayList arrayList) {
        aa3 aa3Var = aa3.EVICTION_REASON_OVERFLOW;
        this.a = i;
        this.b = aa3Var;
        this.c = arrayList;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        if (size() <= this.a) {
            return false;
        }
        this.c.add(new defpackage.lo1(this.b, entry.getValue()));
        return true;
    }
}
