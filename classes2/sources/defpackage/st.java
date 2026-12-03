package defpackage;

import defpackage.l32;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class st implements qo1 {
    public final bn0 a;
    public final a b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends ClassValue {
        @Override // java.lang.ClassValue
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public po1 computeValue(Class cls) {
            cls.getClass();
            return new po1();
        }
    }

    public st(bn0 bn0Var) {
        bn0Var.getClass();
        this.a = bn0Var;
        this.b = b();
    }

    @Override // defpackage.qo1
    public Object a(l61 l61Var, List list) {
        Object objB;
        l61Var.getClass();
        list.getClass();
        ConcurrentHashMap concurrentHashMap = ((po1) this.b.get(w41.a(l61Var))).a;
        Object obj = concurrentHashMap.get(list);
        if (obj == null) {
            try {
                l32.a aVar = l32.b;
                objB = l32.b((y61) this.a.invoke(l61Var, list));
            } catch (Throwable th) {
                l32.a aVar2 = l32.b;
                objB = l32.b(n32.a(th));
            }
            l32 l32VarA = l32.a(objB);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(list, l32VarA);
            obj = objPutIfAbsent == null ? l32VarA : objPutIfAbsent;
        }
        obj.getClass();
        return ((l32) obj).j();
    }

    public final a b() {
        return new a();
    }
}
