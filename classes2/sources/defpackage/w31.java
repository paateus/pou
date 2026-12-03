package defpackage;

import defpackage.ex1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class w31 implements y61 {
    public static final w31 a = new w31();
    public static final y82 b = c92.a("kotlinx.serialization.json.JsonLiteral", ex1.i.a);

    @Override // defpackage.b60
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public v31 deserialize(w40 w40Var) {
        w40Var.getClass();
        i31 i31VarJ = n31.d(w40Var).j();
        if (i31VarJ instanceof v31) {
            return (v31) i31VarJ;
        }
        throw r31.f(-1, "Unexpected JSON element, expected JsonLiteral, had " + g12.b(i31VarJ.getClass()), i31VarJ.toString());
    }

    @Override // defpackage.l92
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(yb0 yb0Var, v31 v31Var) {
        yb0Var.getClass();
        v31Var.getClass();
        n31.h(yb0Var);
        if (v31Var.e()) {
            yb0Var.E(v31Var.d());
            return;
        }
        Long lN = k31.n(v31Var);
        if (lN != null) {
            yb0Var.A(lN.longValue());
            return;
        }
        lz2 lz2VarH = a03.h(v31Var.d());
        if (lz2VarH != null) {
            yb0Var.m(co.F(lz2.b).getDescriptor()).A(lz2VarH.i());
            return;
        }
        Double dH = k31.h(v31Var);
        if (dH != null) {
            yb0Var.g(dH.doubleValue());
            return;
        }
        Boolean boolE = k31.e(v31Var);
        if (boolE != null) {
            yb0Var.l(boolE.booleanValue());
        } else {
            yb0Var.E(v31Var.d());
        }
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return b;
    }
}
