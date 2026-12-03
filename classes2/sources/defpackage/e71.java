package defpackage;

import defpackage.xx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class e71 implements y61 {
    public final y61 a;
    public final y61 b;

    public e71(y61 y61Var, y61 y61Var2) {
        this.a = y61Var;
        this.b = y61Var2;
    }

    public abstract Object a(Object obj);

    public abstract Object b(Object obj);

    public abstract Object c(Object obj, Object obj2);

    @Override // defpackage.b60
    public Object deserialize(w40 w40Var) {
        w40Var.getClass();
        xx xxVarC = w40Var.c(getDescriptor());
        if (xxVarC.y()) {
            return c(xx.a.c(xxVarC, getDescriptor(), 0, this.a, null, 8, null), xx.a.c(xxVarC, getDescriptor(), 1, this.b, null, 8, null));
        }
        Object objC = wx2.a;
        Object objC2 = wx2.a;
        while (true) {
            int i = xxVarC.i(getDescriptor());
            if (i == -1) {
                xxVarC.b(getDescriptor());
                if (objC == wx2.a) {
                    throw new k92("Element 'key' is missing");
                }
                if (objC2 != wx2.a) {
                    return c(objC, objC2);
                }
                throw new k92("Element 'value' is missing");
            }
            if (i == 0) {
                objC = xx.a.c(xxVarC, getDescriptor(), 0, this.a, null, 8, null);
            } else {
                if (i != 1) {
                    throw new k92("Invalid index: " + i);
                }
                objC2 = xx.a.c(xxVarC, getDescriptor(), 1, this.b, null, 8, null);
            }
        }
    }

    @Override // defpackage.l92
    public void serialize(yb0 yb0Var, Object obj) {
        yb0Var.getClass();
        yx yxVarC = yb0Var.c(getDescriptor());
        yxVarC.B(getDescriptor(), 0, this.a, a(obj));
        yxVarC.B(getDescriptor(), 1, this.b, b(obj));
        yxVarC.b(getDescriptor());
    }

    public /* synthetic */ e71(y61 y61Var, y61 y61Var2, d50 d50Var) {
        this(y61Var, y61Var2);
    }
}
