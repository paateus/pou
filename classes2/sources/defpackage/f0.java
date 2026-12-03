package defpackage;

import defpackage.xx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class f0 implements y61 {
    public final Object b(xx xxVar) {
        return xx.a.c(xxVar, getDescriptor(), 1, zs1.a(this, xxVar, xxVar.k(getDescriptor(), 0)), null, 8, null);
    }

    public b60 c(xx xxVar, String str) {
        xxVar.getClass();
        return xxVar.a().d(e(), str);
    }

    public l92 d(yb0 yb0Var, Object obj) {
        yb0Var.getClass();
        obj.getClass();
        return yb0Var.a().e(e(), obj);
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        Object objB;
        w40Var.getClass();
        y82 descriptor = getDescriptor();
        xx xxVarC = w40Var.c(descriptor);
        e12 e12Var = new e12();
        if (xxVarC.y()) {
            objB = b(xxVarC);
        } else {
            Object objC = null;
            while (true) {
                int i = xxVarC.i(getDescriptor());
                if (i != -1) {
                    if (i != 0) {
                        Object obj = e12Var.a;
                        if (i != 1) {
                            StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                            String str = (String) obj;
                            if (str == null) {
                                str = "unknown class";
                            }
                            sb.append(str);
                            sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                            sb.append(i);
                            throw new k92(sb.toString());
                        }
                        if (obj == null) {
                            kn.a("Cannot read polymorphic value before its type token");
                            return null;
                        }
                        e12Var.a = obj;
                        objC = xx.a.c(xxVarC, getDescriptor(), i, zs1.a(this, xxVarC, (String) obj), null, 8, null);
                    } else {
                        e12Var.a = xxVarC.k(getDescriptor(), i);
                    }
                } else {
                    if (objC == null) {
                        dn1.a("Polymorphic value has not been read for class ", (String) e12Var.a);
                        return null;
                    }
                    objB = objC;
                }
            }
        }
        xxVarC.b(descriptor);
        return objB;
    }

    public abstract l61 e();

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        yb0Var.getClass();
        obj.getClass();
        l92 l92VarB = zs1.b(this, yb0Var, obj);
        y82 descriptor = getDescriptor();
        yx yxVarC = yb0Var.c(descriptor);
        yxVarC.v(getDescriptor(), 0, l92VarB.getDescriptor().a());
        yxVarC.B(getDescriptor(), 1, l92VarB, obj);
        yxVarC.b(descriptor);
    }
}
