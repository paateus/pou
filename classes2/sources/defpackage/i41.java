package defpackage;

import defpackage.ex1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class i41 implements y61 {
    public static final i41 a = new i41();
    public static final y82 b = c92.d("kotlinx.serialization.json.JsonPrimitive", ex1.i.a, new y82[0], null, 8, null);

    @Override // defpackage.b60
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public f41 deserialize(w40 w40Var) {
        w40Var.getClass();
        i31 i31VarJ = n31.d(w40Var).j();
        if (i31VarJ instanceof f41) {
            return (f41) i31VarJ;
        }
        throw r31.f(-1, "Unexpected JSON element, expected JsonPrimitive, had " + g12.b(i31VarJ.getClass()), i31VarJ.toString());
    }

    @Override // defpackage.l92
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(yb0 yb0Var, f41 f41Var) {
        yb0Var.getClass();
        f41Var.getClass();
        n31.h(yb0Var);
        if (f41Var instanceof z31) {
            yb0Var.p(a41.a, z31.c);
        } else {
            yb0Var.p(w31.a, (v31) f41Var);
        }
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return b;
    }
}
