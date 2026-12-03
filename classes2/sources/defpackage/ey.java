package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ey implements q92 {
    public final nm0 a;
    public final ConcurrentHashMap b;

    public ey(nm0 nm0Var) {
        nm0Var.getClass();
        this.a = nm0Var;
        this.b = new ConcurrentHashMap();
    }

    @Override // defpackage.q92
    public y61 a(l61 l61Var) {
        Object objPutIfAbsent;
        l61Var.getClass();
        ConcurrentHashMap concurrentHashMap = this.b;
        Class clsA = w41.a(l61Var);
        Object zoVar = concurrentHashMap.get(clsA);
        if (zoVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsA, (zoVar = new zo((y61) this.a.invoke(l61Var))))) != null) {
            zoVar = objPutIfAbsent;
        }
        return ((zo) zoVar).a;
    }
}
