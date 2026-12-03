package defpackage;

import defpackage.f92;
import defpackage.js2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class bb3 {
    public static final y82 a(y82 y82Var, u92 u92Var) {
        y82 y82VarA;
        y82Var.getClass();
        u92Var.getClass();
        if (!vz0.a(y82Var.getKind(), f92.a.a)) {
            return y82Var.isInline() ? a(y82Var.h(0), u92Var) : y82Var;
        }
        y82 y82VarB = l10.b(u92Var, y82Var);
        return (y82VarB == null || (y82VarA = a(y82VarB, u92Var)) == null) ? y82Var : y82VarA;
    }

    public static final ab3 b(v21 v21Var, y82 y82Var) {
        v21Var.getClass();
        y82Var.getClass();
        f92 kind = y82Var.getKind();
        if (kind instanceof ws1) {
            return ab3.POLY_OBJ;
        }
        if (vz0.a(kind, js2.b.a)) {
            return ab3.LIST;
        }
        if (!vz0.a(kind, js2.c.a)) {
            return ab3.OBJ;
        }
        y82 y82VarA = a(y82Var.h(0), v21Var.a());
        f92 kind2 = y82VarA.getKind();
        if ((kind2 instanceof ex1) || vz0.a(kind2, f92.b.a)) {
            return ab3.MAP;
        }
        if (v21Var.e().b()) {
            return ab3.LIST;
        }
        throw r31.d(y82VarA);
    }
}
