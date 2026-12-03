package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class ub3 {
    public static final Object a(r10 r10Var) {
        Object objF;
        a20 context = r10Var.getContext();
        j21.f(context);
        r10 r10VarC = wz0.c(r10Var);
        u60 u60Var = r10VarC instanceof u60 ? (u60) r10VarC : null;
        if (u60Var == null) {
            objF = j03.a;
        } else {
            if (v60.d(u60Var.d, context)) {
                u60Var.l(context, j03.a);
            } else {
                tb3 tb3Var = new tb3();
                a20 a20VarPlus = context.plus(tb3Var);
                j03 j03Var = j03.a;
                u60Var.l(a20VarPlus, j03Var);
                objF = (!tb3Var.b || v60.e(u60Var)) ? xz0.f() : j03Var;
            }
            objF = xz0.f();
        }
        if (objF == xz0.f()) {
            t40.c(r10Var);
        }
        return objF == xz0.f() ? objF : j03.a;
    }
}
