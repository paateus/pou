package defpackage;

import defpackage.ex1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class nr2 implements y61 {
    public static final nr2 a = new nr2();
    public static final y82 b = new gx1("kotlin.String", ex1.i.a);

    @Override // defpackage.b60
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String deserialize(w40 w40Var) {
        w40Var.getClass();
        return w40Var.t();
    }

    @Override // defpackage.l92
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(yb0 yb0Var, String str) {
        yb0Var.getClass();
        str.getClass();
        yb0Var.E(str);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return b;
    }
}
