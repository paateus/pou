package defpackage;

import defpackage.l32;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class fy implements qo1 {
    public final bn0 a;
    public final ConcurrentHashMap b;

    public fy(bn0 bn0Var) {
        bn0Var.getClass();
        this.a = bn0Var;
        this.b = new ConcurrentHashMap();
    }

    @Override // defpackage.qo1
    public Object a(l61 l61Var, List list) {
        Object objB;
        Object objPutIfAbsent;
        l61Var.getClass();
        list.getClass();
        ConcurrentHashMap concurrentHashMap = this.b;
        Class clsA = w41.a(l61Var);
        Object po1Var = concurrentHashMap.get(clsA);
        if (po1Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsA, (po1Var = new po1()))) != null) {
            po1Var = objPutIfAbsent;
        }
        ConcurrentHashMap concurrentHashMap2 = ((po1) po1Var).a;
        Object obj = concurrentHashMap2.get(list);
        if (obj == null) {
            try {
                l32.a aVar = l32.b;
                objB = l32.b((y61) this.a.invoke(l61Var, list));
            } catch (Throwable th) {
                l32.a aVar2 = l32.b;
                objB = l32.b(n32.a(th));
            }
            l32 l32VarA = l32.a(objB);
            Object objPutIfAbsent2 = concurrentHashMap2.putIfAbsent(list, l32VarA);
            obj = objPutIfAbsent2 == null ? l32VarA : objPutIfAbsent2;
        }
        obj.getClass();
        return ((l32) obj).j();
    }
}
