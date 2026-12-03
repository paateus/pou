package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class a60 {
    public final Map a = z20.a(1);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
    }

    public final Object a(y82 y82Var, a aVar) {
        y82Var.getClass();
        aVar.getClass();
        Map map = (Map) this.a.get(y82Var);
        Object obj = map != null ? map.get(aVar) : null;
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public final Object b(y82 y82Var, a aVar, lm0 lm0Var) {
        y82Var.getClass();
        aVar.getClass();
        lm0Var.getClass();
        Object objA = a(y82Var, aVar);
        if (objA != null) {
            return objA;
        }
        Object objInvoke = lm0Var.invoke();
        c(y82Var, aVar, objInvoke);
        return objInvoke;
    }

    public final void c(y82 y82Var, a aVar, Object obj) {
        y82Var.getClass();
        aVar.getClass();
        obj.getClass();
        Map map = this.a;
        Object objA = map.get(y82Var);
        if (objA == null) {
            objA = z20.a(1);
            map.put(y82Var, objA);
        }
        ((Map) objA).put(aVar, obj);
    }
}
