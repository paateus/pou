package defpackage;

import defpackage.f92;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class a41 implements y61 {
    public static final a41 a = new a41();
    public static final y82 b = c92.d("kotlinx.serialization.json.JsonNull", f92.b.a, new y82[0], null, 8, null);

    @Override // defpackage.b60
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public z31 deserialize(w40 w40Var) {
        w40Var.getClass();
        n31.g(w40Var);
        if (w40Var.x()) {
            throw new g31("Expected 'null' literal");
        }
        w40Var.p();
        return z31.c;
    }

    @Override // defpackage.l92
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(yb0 yb0Var, z31 z31Var) {
        yb0Var.getClass();
        z31Var.getClass();
        n31.h(yb0Var);
        yb0Var.f();
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return b;
    }
}
