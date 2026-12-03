package defpackage;

import defpackage.ex1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class qo implements y61 {
    public static final qo a = new qo();
    public static final y82 b = new gx1("kotlin.Byte", ex1.b.a);

    @Override // defpackage.b60
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Byte deserialize(w40 w40Var) {
        w40Var.getClass();
        return Byte.valueOf(w40Var.A());
    }

    public void b(yb0 yb0Var, byte b2) {
        yb0Var.getClass();
        yb0Var.k(b2);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public /* bridge */ /* synthetic */ void serialize(yb0 yb0Var, Object obj) {
        b(yb0Var, ((Number) obj).byteValue());
    }
}
