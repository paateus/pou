package defpackage;

import defpackage.ex1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class h80 implements y61 {
    public static final h80 a = new h80();
    public static final y82 b = new gx1("kotlin.Double", ex1.d.a);

    @Override // defpackage.b60
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Double deserialize(w40 w40Var) {
        w40Var.getClass();
        return Double.valueOf(w40Var.H());
    }

    public void b(yb0 yb0Var, double d) {
        yb0Var.getClass();
        yb0Var.g(d);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public /* bridge */ /* synthetic */ void serialize(yb0 yb0Var, Object obj) {
        b(yb0Var, ((Number) obj).doubleValue());
    }
}
