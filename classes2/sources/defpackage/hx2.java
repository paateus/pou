package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class hx2 {
    public static final Object a(v21 v21Var, i31 i31Var, b60 b60Var) {
        w40 g41Var;
        v21Var.getClass();
        i31Var.getClass();
        b60Var.getClass();
        if (i31Var instanceof b41) {
            g41Var = new n41(v21Var, (b41) i31Var, null, null, 12, null);
        } else if (i31Var instanceof w21) {
            g41Var = new p41(v21Var, (w21) i31Var);
        } else {
            if (!(i31Var instanceof v31 ? true : vz0.a(i31Var, z31.c))) {
                iq3.a();
                return null;
            }
            g41Var = new g41(v21Var, (f41) i31Var);
        }
        return g41Var.r(b60Var);
    }

    public static final Object b(v21 v21Var, String str, b41 b41Var, b60 b60Var) {
        v21Var.getClass();
        str.getClass();
        b41Var.getClass();
        b60Var.getClass();
        return new n41(v21Var, b41Var, str, b60Var.getDescriptor()).r(b60Var);
    }
}
