package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class f implements y61 {
    public /* synthetic */ f(d50 d50Var) {
        this();
    }

    public static /* synthetic */ void i(f fVar, xx xxVar, int i, Object obj, boolean z, int i2, Object obj2) {
        if (obj2 != null) {
            nk.a("Super calls with default arguments not supported in this target, function: readElement");
            return;
        }
        if ((i2 & 8) != 0) {
            z = true;
        }
        fVar.h(xxVar, i, obj, z);
    }

    public abstract Object a();

    public abstract int b(Object obj);

    public abstract void c(Object obj, int i);

    public abstract Iterator d(Object obj);

    public Object deserialize(w40 w40Var) {
        w40Var.getClass();
        return f(w40Var, null);
    }

    public abstract int e(Object obj);

    public final Object f(w40 w40Var, Object obj) {
        Object objA;
        w40Var.getClass();
        if (obj == null || (objA = k(obj)) == null) {
            objA = a();
        }
        Object obj2 = objA;
        int iB = b(obj2);
        xx xxVarC = w40Var.c(getDescriptor());
        if (!xxVarC.y()) {
            while (true) {
                int i = xxVarC.i(getDescriptor());
                if (i == -1) {
                    break;
                }
                i(this, xxVarC, iB + i, obj2, false, 8, null);
            }
        } else {
            g(xxVarC, obj2, iB, j(xxVarC, obj2));
        }
        xxVarC.b(getDescriptor());
        return l(obj2);
    }

    public abstract void g(xx xxVar, Object obj, int i, int i2);

    public abstract void h(xx xxVar, int i, Object obj, boolean z);

    public final int j(xx xxVar, Object obj) {
        int iE = xxVar.e(getDescriptor());
        c(obj, iE);
        return iE;
    }

    public abstract Object k(Object obj);

    public abstract Object l(Object obj);

    public f() {
    }
}
