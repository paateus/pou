package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ob1 {
    public static final ob1 a;
    public static final mb1 b;

    static {
        ob1 ob1Var = new ob1();
        a = ob1Var;
        cu2.f("kotlinx.coroutines.fast.service.loader", true);
        b = ob1Var.a();
    }

    public final mb1 a() throws Throwable {
        Object next;
        mb1 mb1VarE;
        try {
            List listT = x82.t(v82.d(ServiceLoader.load(nb1.class, nb1.class.getClassLoader()).iterator()));
            Iterator it = listT.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iC = ((nb1) next).c();
                    do {
                        Object next2 = it.next();
                        int iC2 = ((nb1) next2).c();
                        if (iC < iC2) {
                            next = next2;
                            iC = iC2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            nb1 nb1Var = (nb1) next;
            if (nb1Var != null && (mb1VarE = pb1.e(nb1Var, listT)) != null) {
                return mb1VarE;
            }
            pb1.b(null, null, 3, null);
            return null;
        } catch (Throwable th) {
            pb1.b(th, null, 2, null);
            return null;
        }
    }
}
