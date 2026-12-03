package defpackage;

import defpackage.ex1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class fh0 implements y61 {
    public static final fh0 a = new fh0();
    public static final y82 b = new gx1("kotlin.Float", ex1.e.a);

    @Override // defpackage.b60
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float deserialize(w40 w40Var) {
        w40Var.getClass();
        return Float.valueOf(w40Var.F());
    }

    public void b(yb0 yb0Var, float f) {
        yb0Var.getClass();
        yb0Var.o(f);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public /* bridge */ /* synthetic */ void serialize(yb0 yb0Var, Object obj) {
        b(yb0Var, ((Number) obj).floatValue());
    }
}
