package defpackage;

import defpackage.a20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class lv2 {
    public static final ot2 a = new ot2("NO_THREAD_ELEMENTS");
    public static final bn0 b = new bn0() { // from class: iv2
        @Override // defpackage.bn0
        public final Object invoke(Object obj, Object obj2) {
            return lv2.b(obj, (a20.b) obj2);
        }
    };
    public static final bn0 c = new bn0() { // from class: jv2
        @Override // defpackage.bn0
        public final Object invoke(Object obj, Object obj2) {
            return lv2.a((hv2) obj, (a20.b) obj2);
        }
    };
    public static final bn0 d = new bn0() { // from class: kv2
        @Override // defpackage.bn0
        public final Object invoke(Object obj, Object obj2) {
            return lv2.c((qv2) obj, (a20.b) obj2);
        }
    };

    public static hv2 a(hv2 hv2Var, a20.b bVar) {
        if (hv2Var != null) {
            return hv2Var;
        }
        if (bVar instanceof hv2) {
            return (hv2) bVar;
        }
        return null;
    }

    public static Object b(Object obj, a20.b bVar) {
        if (!(bVar instanceof hv2)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
    }

    public static qv2 c(qv2 qv2Var, a20.b bVar) {
        if (bVar instanceof hv2) {
            hv2 hv2Var = (hv2) bVar;
            qv2Var.a(hv2Var, hv2Var.updateThreadContext(qv2Var.a));
        }
        return qv2Var;
    }

    public static final void d(a20 a20Var, Object obj) {
        if (obj == a) {
            return;
        }
        if (obj instanceof qv2) {
            ((qv2) obj).b(a20Var);
            return;
        }
        Object objFold = a20Var.fold(null, c);
        objFold.getClass();
        ((hv2) objFold).restoreThreadContext(a20Var, obj);
    }

    public static final Object e(a20 a20Var) {
        Object objFold = a20Var.fold(0, b);
        objFold.getClass();
        return objFold;
    }

    public static final Object f(a20 a20Var, Object obj) {
        if (obj == null) {
            obj = e(a20Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return a20Var.fold(new qv2(a20Var, ((Number) obj).intValue()), d);
        }
        obj.getClass();
        return ((hv2) obj).updateThreadContext(a20Var);
    }
}
